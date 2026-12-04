<?php

require_once("Model.php");
header("Content-Type: application/json");

// Connexion à la base de données
try {
    $pdo = (new Model())->getConnexion();
} catch (PDOException $e) {
    http_response_code(500);
    echo json_encode(array("error" => "Failed to connect to database"));
    exit();
}

// Récupération des publications
$q = $pdo->prepare("UPDATE pdv SET 
IdPdv = :IdPdv, Nom = :Nom, Numero = :Numero, 
Wilaya = :Wilaya, Commune = :Commune, Statut = :Statut, 
Journee = :Journee, IdCommercial = :IdCommercial, Longitude = :Longitude, Latitude = :Latitude WHERE Id = :Id");
$q->bindValue(":Id", $_POST['Id'] ?? "");
$q->bindValue(":IdPdv", $_POST['IdPdv'] ?? "");
$q->bindValue(":Nom", $_POST['Nom'] ?? "");
$q->bindValue(":Numero", $_POST['Numero'] ?? "");
$q->bindValue(":Wilaya", $_POST['Wilaya'] ?? "");
$q->bindValue(":Commune", $_POST['Commune'] ?? "");
$q->bindValue(":Statut", $_POST['Statut'] ?? "");
$q->bindValue(":Journee", $_POST['Journee'] ?? "");
$q->bindValue(":IdCommercial", $_POST['IdCommercial'] ?? "");
$q->bindValue(":Longitude", $_POST['Longitude'] ?? "");
$q->bindValue(":Latitude", $_POST['Latitude'] ?? "");

$resultQ = $q->execute();

$array = array();
if ($resultQ === TRUE) {
    
    http_response_code(200);
    $result["statut"] = "success";
    echo json_encode($result);
    exit();
} else {
    
    http_response_code(200);
    $result["statut"] = "failed";
    echo json_encode($result);
    exit();
}

