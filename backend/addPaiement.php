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
$q = $pdo->prepare("INSERT INTO paiement 
(IdComm, IdPdv, IdUser, DatePaiement) 
VALUES (:IdComm, :IdPdv, :IdUser, :DatePaiement)");
$q->bindValue(":IdComm", $_POST['IdComm'] ?? "");
$q->bindValue(":IdPdv", $_POST['IdPdv'] ?? "");
$q->bindValue(":IdUser", $_POST['IdUser'] ?? "");
$q->bindValue(":DatePaiement", $_POST['DatePaiement'] ?? "");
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

