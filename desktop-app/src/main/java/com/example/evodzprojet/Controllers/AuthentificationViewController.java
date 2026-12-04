package com.example.evodzprojet.Controllers;

import com.example.evodzprojet.Session.User;
import com.jfoenix.controls.JFXButton;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.methods.RequestBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Objects;

public class AuthentificationViewController {


    @FXML
    private JFXButton buttonSeConn;

    @FXML
    private PasswordField motDePasseInPuT;

    @FXML
    private TextField numInPut;

    Alert alert;


    @FXML
    void connexionClicked(ActionEvent event) {
          System.out.println("test");
        if (!numInPut.getText().toString().equals("") && !motDePasseInPuT.getText().toString().equals("")){

            Thread t = new Thread(() -> {
                CloseableHttpClient httpclient = HttpClients.createDefault();
                try {

                    System.out.println("Params are : "+ numInPut.getText().toString()+" "+motDePasseInPuT.getText().toString());
                    HttpUriRequest httppost = RequestBuilder.post()
                            .setUri(new URI("http://localhost/EasyVente/connexion.php"))
                            .addParameter("Pseudo", numInPut.getText().toString())
                            .addParameter("MotPasse", motDePasseInPuT.getText().toString())
                            .build();

                    try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                        Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));
                        System.out.println("resultat"+ obj.toString());
                        String statut = (String) ((JSONObject) obj).get("statut");
                        System.out.println("Statut est "+statut);
                        if (statut.equals("success")) {
                            JSONObject jsonObject = (JSONObject) ((JSONArray)((JSONObject) obj).get("user")).get(0);
                            User.Id = jsonObject.get("Id").toString();
                            User.Pseudo = jsonObject.get("Pseudo").toString();
                            User.MotPasse = jsonObject.get("MotPasse").toString();
                            User.Statut = jsonObject.get("Statut").toString();
                            User.DateCreation = jsonObject.get("DateCreation").toString();

                            Platform.runLater(() -> {
                                Parent root = null;
                                try {
                                    root = FXMLLoader.load(getClass().getResource("/com/example/evodzprojet/Views/Views/evoMainView.fxml"));
                                    Stage stage = new Stage();
                                    stage.setTitle("Easy Vente");
                                    stage.setScene(new Scene(root, 900, 600));
                                    stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
                                    stage.show();
                                    // Hide this current window (if this is what you want)
                                    ((Node) (event.getSource())).getScene().getWindow().hide();
                                } catch (IOException e) {}
                            });

                        } else {
                            Platform.runLater(() -> {
                                alert.setContentText("Veuillez vérifier vos coordonnées de connexion.");
                                alert.showAndWait();
                                try {
                                    response.close();
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            });
                        }

                    }
                } catch (URISyntaxException | IOException | ParseException e) {
                    Platform.runLater(() -> {
                        alert.setContentText("Veuillez vérifier vos coordonnées de connexion.");
                        alert.showAndWait();

                    });
                }

            });
            t.start();

        } else {
            alert.setContentText("Veuillez remplir tous les champs");
            alert.showAndWait();
        }

    }

    @FXML
    void initialize() {

        alert = new Alert(Alert.AlertType.ERROR);
        Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(String.valueOf(AuthentificationViewController.class.getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
        alert.setTitle("Erreur dans l'authentification");
        alert.setHeaderText("Coordonnées incorrectes");
        alert.setContentText("Veuillez vérifier vos coordonnées de connexion ou contacter l'administrateur");
    }
}
