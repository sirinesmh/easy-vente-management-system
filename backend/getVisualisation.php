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
FROM commercial WHERE Statut = :Statut 
ORDER BY Wilaya ASC");
$q->bindValue(":Statut", "1");
$q->execute();

$array = array();
while ($item = $q->fetch(PDO::FETCH_ASSOC)) {
    $arrayInter = array();
    $sth = $pdo->prepare("SELECT *
    FROM pdv 
    WHERE Statut = :Statut AND IdCommercial = :IdCommercial AND UPPER(Journee) = UPPER(:Journee)");
    $sth->bindValue(":Journee", $_POST['Journee'] ?? "");
    $sth->bindValue(":IdCommercial", $item['IdComm']);
    $sth->bindValue(":Statut", "1");
    $sth->execute();

    while($itemInter = $sth->fetch(PDO::FETCH_ASSOC)) {
        
        $sth1 = $pdo->prepare("SELECT Id FROM Paiement WHERE IdComm = :IdComm 
        And IdPdv = :IdPdv AND CAST(DatePaiement AS DATE) = :DatePaiement");
        $sth1->bindValue(':IdComm',           $item["Id"],              PDO::PARAM_STR);
        $sth1->bindValue(':DatePaiement',           $_POST['Date'] ?? "",              PDO::PARAM_STR);
        $sth1->bindValue(':IdPdv',                $itemInter["Id"],                           PDO::PARAM_STR);
        $sth1->execute();
        $ok1 = $sth1->fetch(PDO::FETCH_ASSOC);
	if(is_null($ok1) || !$ok1){

        	$itemInter += ["StatutPaiement" => "0"];
	} else {
		$itemInter += ["StatutPaiement" => "1"];
}
        array_push($arrayInter, $itemInter);

    }
    $item += ["pdv" => $arrayInter];
    
    array_push($array, $item);

}

// Envoi de la réponse
http_response_code(200);
$result["statut"] = "success";
$result["visualisation"] = $array;
echo json_encode($result);
exit();
