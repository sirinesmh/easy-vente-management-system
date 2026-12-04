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

$q = $pdo->prepare("SELECT * 
FROM user 
WHERE Pseudo = :Pseudo AND MotPasse = :MotPasse");
$q->bindValue(":Pseudo", $_POST['Pseudo'] ?? "");
$q->bindValue(":MotPasse", $_POST['MotPasse'] ?? "");
$q->execute();

$array = array();
if ($item = $q->fetch(PDO::FETCH_ASSOC)) {
    array_push($array, $item);

    // Envoi de la réponse
    http_response_code(200);
    $result["statut"] = "success";
    $result["user"] = $array;
    echo json_encode($result);
} else {

    // Envoi de la réponse
    http_response_code(200);
    $result["statut"] = "failed";
    echo json_encode($result);
}


// Envoi de la réponse
exit();
