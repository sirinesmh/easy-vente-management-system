<?php

require_once("Class/Model.php");
header("Content-Type: application/json");

// Vérification des paramètres
if (!isset($_GET['Id']) || !isset($_GET['PhoneNumber'])) {
    http_response_code(400);
    echo json_encode(array("error" => "Missing parameters"));
    exit();
}

$clientId = intval($_GET['Id']);
$phoneNumber = $_GET['PhoneNumber'];

// Connexion à la base de données
try {
    $pdo = (new Model())->getConnexion();
} catch (PDOException $e) {
    http_response_code(500);
    echo json_encode(array("error" => "Failed to connect to database"));
    exit();
}

// Vérification de l'authentification
// Vérification de l'existence du client
$stmt = $pdo->prepare("SELECT * FROM Client WHERE IdClient = :clientId AND PhoneNumber = :phoneNumber");
$stmt->bindValue(":clientId", $clientId);
$stmt->bindValue(":phoneNumber", $phoneNumber);
$stmt->execute();

if ($stmt->rowCount() == 0) {
    http_response_code(401);
    echo json_encode(array("error" => "Invalid credentials"));
    exit();
}

// Récupération des publications
$q = $pdo->prepare("SELECT Publication.*, Coiffeur.Nom AS nomCoiffeur, Coiffeur.URLImage AS imageCoiffeur FROM Publication, Coiffeur WHERE Publication.IdCoiffeur = Coiffeur.IdCoiffeur ORDER BY DatePublication DESC");
$q->execute();

$publicationsArray = array();
while ($publicationItem = $q->fetch(PDO::FETCH_ASSOC)) {
    $sth = $pdo->prepare("SELECT Id FROM PublicationsLike WHERE IdPublication = :IdPublication And IdClient = :IdClient");
    $sth->bindValue(':IdPublication',           $publicationItem["Id"],              PDO::PARAM_INT);
    $sth->bindValue(':IdClient',                $clientId,                           PDO::PARAM_INT);
    $sth->execute();
    $ok = $sth->fetch(PDO::FETCH_ASSOC);
    $publicationItem += ["like" => is_null($ok["Id"]) ? "Non" : "Oui"];
    
    if ($publicationItem["TypeDePublication"] == 7) {
        $sth = $pdo->prepare("SELECT COUNT(*) AS TotalVote FROM VoteSondage WHERE IdSondage = :IdSondage");
        $sth->bindValue(':IdSondage',               $publicationItem["Id"],              PDO::PARAM_INT);
        $sth->execute();
        $ok = $sth->fetchAll(PDO::FETCH_ASSOC);
        $publicationItem += $ok[0];
        
        $sth = $pdo->prepare("SELECT Id, IdChoix FROM VoteSondage WHERE IdSondage = :IdSondage And IdProfile = :IdProfile");
        $sth->bindValue(':IdSondage',               $publicationItem["Id"],              PDO::PARAM_INT);
        $sth->bindValue(':IdProfile',               $clientId,                           PDO::PARAM_INT);
        $sth->execute();
        $ok = $sth->fetch(PDO::FETCH_ASSOC);
        $publicationItem += ["IsVoted" => is_null($ok["Id"]) ? "Non" : "Oui"];
        $publicationItem += ["IdChoixVote" => is_null($ok["IdChoix"]) ? "-1" : $ok["IdChoix"]];
        
        $sth = $pdo->prepare("
                            SELECT * FROM (SELECT Sondage.*, 0 AS NombreDeVote FROM Sondage WHERE IdPublication = :IdPublication AND Id NOT IN (SELECT IdChoix FROM VoteSondage WHERE IdPublication = :IdPublication)
                            UNION
                            SELECT Sondage.*, COUNT(VoteSondage.Id) AS NombreDeVote FROM Sondage, VoteSondage WHERE Sondage.IdPublication = :IdPublication AND Sondage.IdPublication = VoteSondage.IdSondage AND Sondage.Id IN (SELECT DISTINCT(IdChoix) FROM VoteSondage WHERE IdPublication = :IdPublication)) AS t ORDER BY Ordre ASC");
        $sth->bindValue(':IdPublication',           $publicationItem["Id"],              PDO::PARAM_INT);
        $sth->execute();
        $ok = $sth->fetchAll(PDO::FETCH_ASSOC);
        $publicationItem += ["ChoixSondage" => $ok];
    } else if ($publicationItem["TypeDePublication"] == 3) {
        $sth = $pdo->prepare("SELECT URLImage FROM ImagesPublications WHERE IdPublication = :IdPublication ORDER BY Id ASC");
        $sth->bindValue(':IdPublication',           $publicationItem["Id"],              PDO::PARAM_INT);
        $sth->execute();
        $ok = $sth->fetchAll(PDO::FETCH_ASSOC);
        $publicationItem += ["ImagesCaroussel" => $ok];
    }
    
    array_push($publicationsArray, $publicationItem);

}

// Envoi de la réponse
http_response_code(200);
$result["statut"] = "success";
$result["publications"] = $publicationsArray;
echo json_encode($result);
exit();
