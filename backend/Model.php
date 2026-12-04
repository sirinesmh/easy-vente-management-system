<?php
class Model
{
	private  $host       =   'localhost';
	private  $dbname     =   'easyventes_bdd';
	private  $username   =   'root';
	private  $password   =   '';

	public function __construct()
	{
		try {
			$this->connexion = new PDO("mysql:host=$this->host;port=3306;dbname=$this->dbname", $this->username, $this->password);
    		//$this->connexion->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
        } catch (PDOException $e) {
            http_response_code(500);
            echo json_encode(array("error" => "Failed to connect to database"));
            exit();
        }
	}

	public function getConnexion()
	{
		return $this->connexion;
	}
}
