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
$q = $pdo->prepare("SELECT * 
FROM commercial 
ORDER BY ABS(IdComm) ASC");
$q->execute();

$array = array();
while ($item = $q->fetch(PDO::FETCH_ASSOC)) {
    
    array_push($array, $item);

}

// Envoi de la réponse
http_response_code(200);
$result["statut"] = "success";
$result["commerciaux"] = $array;
echo json_encode($result);
exit();
