package com.example.evodzprojet.Controllers;

import com.example.evodzprojet.Items.CommerciauxItem;
import com.example.evodzprojet.Items.PdvItem;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXToggleButton;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import org.apache.http.client.ClientProtocolException;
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

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;


public class FormulairePdvController {


    @FXML
    private JFXButton buttonGpsPdv;

    @FXML
    private TextField latitudePdvInPut;

    @FXML
    private TextField longitudePdvInPut;


    @FXML
    private JFXButton buttonAjoutPdv;

    @FXML
    private JFXButton buttonAnnulerPdv;

    @FXML
    private TextField communePdvInPut;

    @FXML
    private TextField idPdvInPut;

    @FXML
    private ChoiceBox<String> journesPdvInPut;

    String[] journesPdv = {"Dimanche", "Lundi","Mardi","Mercredi","Jeudi","Vendredi","Samedi" };


    @FXML
    private ChoiceBox<String> commPdvInPut;

    @FXML
    private TextField nomPdvInPut;

    @FXML
    private TextField numPdvInPut;

    @FXML
    private JFXRadioButton statutActif;

    @FXML
    private JFXRadioButton statutInactif;


    @FXML
    private TextField wilayaPdvInPut;

    private PdvItem pdvItem = new PdvItem("","","","","","","","",null,"","","");
    private String typeClick = "ajout";
    private EvoMainViewController evoMainViewMainController;
    private MouleCommVisualController mouleCommVisualController;


    public void radioGroupe(){

        ToggleGroup toggleGroup = new ToggleGroup();

        statutInactif.setToggleGroup(toggleGroup);
        statutActif.setToggleGroup(toggleGroup);

    }
    @FXML
    void ajoutPdvClicked(ActionEvent event) {
        if (nomPdvInPut.getText().isEmpty()
                || idPdvInPut.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Veuillez remplir tous les champs");
            alert.showAndWait();
        } else {
            if (typeClick.equals("ajout")) {

                Thread t = new Thread(() -> {
                    CloseableHttpClient httpclient = HttpClients.createDefault();

                    try {
                        HttpUriRequest httppost = RequestBuilder.post()
                                .setUri(new URI("http://localhost/EasyVente/addPdv.php"))
                                .addParameter("IdPdv", idPdvInPut.getText().toString())
                                .addParameter("Nom", nomPdvInPut.getText().toString())
                                .addParameter("Numero", numPdvInPut.getText().toString())
                                .addParameter("Wilaya", wilayaPdvInPut.getText().toString())
                                .addParameter("Commune", communePdvInPut.getText().toString())
                                .addParameter("Statut", statutActif.isSelected() ? "1":"0")
                                .addParameter("Longitude", longitudePdvInPut.getText().toString())
                                .addParameter("Latitude", latitudePdvInPut.getText().toString())
                                .addParameter("Journee", journesPdvInPut.getValue().toString())
                                .addParameter("IdCommercial", idCommercial)


                                .build();

                        try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                            Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));

                            String statut = (String) ((JSONObject) obj).get("statut");
                            Platform.runLater(() -> {
                                if (statut.equals("success")) {
                                    evoMainViewMainController.setPdvData();
                                    ((Stage) nomPdvInPut.getScene().getWindow()).close();

                                } else {
                                    System.out.println("NON");
                                }
                                try {
                                    response.close();
                                } catch (IOException e) {
                                    System.out.println("Ajout impossible trouvé "+e);
                                    throw new RuntimeException(e);
                                }
                            });

                        }
                    } catch (URISyntaxException | IOException | ParseException e) {
                        System.out.println("Ajout impossible trouvé "+e);

                    }

                });
                t.start();
            }else {
                Thread t = new Thread(() -> {
                    CloseableHttpClient httpclient = HttpClients.createDefault();

                    try {
                        HttpUriRequest httppost = RequestBuilder.post()
                                .setUri(new URI("http://localhost/EasyVente/updatePdv.php"))
                                .addParameter("Id", pdvItem.getId())
                                .addParameter("IdPdv", idPdvInPut.getText().toString())
                                .addParameter("Nom", nomPdvInPut.getText().toString())
                                .addParameter("Numero", numPdvInPut.getText().toString())
                                .addParameter("Wilaya", wilayaPdvInPut.getText().toString())
                                .addParameter("Longitude", longitudePdvInPut.getText().toString())
                                .addParameter("Latitude", latitudePdvInPut.getText().toString())
                                .addParameter("Commune", communePdvInPut.getText().toString())
                                .addParameter("Statut", statutActif.isSelected() ? "1":"0")
                                .addParameter("Journee", journesPdvInPut.getValue().toString())
                                .addParameter("IdCommercial", idCommercial)


                                .build();

                        try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                            Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));

                            String statut = (String) ((JSONObject) obj).get("statut");
                            Platform.runLater(() -> {
                                if (statut.equals("success")) {
                                    evoMainViewMainController.setPdvData();
                                    ((Stage) nomPdvInPut.getScene().getWindow()).close();
                                } else {
                                    System.out.println("NON");
                                }
                                try {
                                    response.close();
                                } catch (IOException e) {

                                    System.out.println("Modification impossible trouvé "+e);
                                    throw new RuntimeException(e);
                                }
                            });

                        }
                    } catch (URISyntaxException | IOException | ParseException e) {
                        System.out.println("Modification impossible trouvé "+e);

                    }

                });
                t.start();

            }

        }
    }
    void setPdv(EvoMainViewController evoMainViewController, PdvItem pdvItem, String typeClick){
        this.evoMainViewMainController = evoMainViewController;
        this.pdvItem = pdvItem;
        this.typeClick = typeClick;
        if (typeClick.equals("ajout")) {
            buttonAjoutPdv.setText("Ajouter");
        } else if (typeClick.equals("modification")){
            buttonAjoutPdv.setText("Modifier");
            nomPdvInPut.setText(pdvItem.getNom());
            idPdvInPut.setText(pdvItem.getIdPdv());
            latitudePdvInPut.setText(pdvItem.getLatitude());
            longitudePdvInPut.setText(pdvItem.getLongitude());
            wilayaPdvInPut.setText(pdvItem.getWilaya());
            numPdvInPut.setText(pdvItem.getNumero());
            communePdvInPut.setText(pdvItem.getCommune());
            if(pdvItem.getCommercialPdv() != null){
                commPdvInPut.setValue(pdvItem.getCommercialPdv().getNom());
                idCommercial = pdvItem.getCommercialPdv().getIdComm();
            }
            journesPdvInPut.setValue(pdvItem.getJournees());
            if(pdvItem.getStatut().equals("0")){
                statutInactif.setSelected(true);
            }else{
                statutActif.setSelected(true);
            }
        } else if (typeClick.equals("affichage")){
            buttonAjoutPdv.setVisible(false);
            buttonAnnulerPdv.setVisible(true);
            buttonAnnulerPdv.setText("Fermer");
            nomPdvInPut.setText(pdvItem.getNom());
            idPdvInPut.setText(pdvItem.getIdPdv());
            latitudePdvInPut.setText(pdvItem.getLatitude());
            longitudePdvInPut.setText(pdvItem.getLongitude());
            wilayaPdvInPut.setText(pdvItem.getWilaya());
            numPdvInPut.setText(pdvItem.getNumero());
            communePdvInPut.setText(pdvItem.getCommune());
            if(pdvItem.getCommercialPdv() != null){
                commPdvInPut.setValue(pdvItem.getCommercialPdv().getNom());
                idCommercial = pdvItem.getCommercialPdv().getIdComm();
            }
            journesPdvInPut.setValue(pdvItem.getJournees());
            if(pdvItem.getStatut().equals("0")){
                statutInactif.setSelected(true);
            }else{
                statutActif.setSelected(true);
            }

            nomPdvInPut.setEditable(false);
            idPdvInPut.setEditable(false);
            wilayaPdvInPut.setEditable(false);
            statutActif.setDisable(true);
            statutInactif.setDisable(true);
            numPdvInPut.setEditable(false);
            communePdvInPut.setEditable(false);
            journesPdvInPut.setDisable(true);
            journesPdvInPut.setOpacity(1);
            commPdvInPut.setDisable(true);
            commPdvInPut.setOpacity(1);
            latitudePdvInPut.setEditable(false);
            longitudePdvInPut.setEditable(false);

        }
    }

    void setPdvV(MouleCommVisualController mouleCommVisualController, PdvItem pdvItem, String typeClick){
        this.mouleCommVisualController = mouleCommVisualController;
        this.pdvItem = pdvItem;
        this.typeClick = typeClick;
        if (typeClick.equals("ajout")) {
            buttonAjoutPdv.setText("Ajouter");
        } else if (typeClick.equals("modification")){
            buttonAjoutPdv.setText("Modifier");
            nomPdvInPut.setText(pdvItem.getNom());
            idPdvInPut.setText(pdvItem.getIdPdv());
            latitudePdvInPut.setText(pdvItem.getLatitude());
            longitudePdvInPut.setText(pdvItem.getLongitude());
            wilayaPdvInPut.setText(pdvItem.getWilaya());
            numPdvInPut.setText(pdvItem.getNumero());
            communePdvInPut.setText(pdvItem.getCommune());
            if(pdvItem.getCommercialPdv() != null){
                commPdvInPut.setValue(pdvItem.getCommercialPdv().getNom());
                idCommercial = pdvItem.getCommercialPdv().getIdComm();
            }
            journesPdvInPut.setValue(pdvItem.getJournees());
            if(pdvItem.getStatut().equals("0")){
                statutInactif.setSelected(true);
            }else{
                statutActif.setSelected(true);
            }
        } else if (typeClick.equals("affichage")){
            buttonAjoutPdv.setVisible(false);
            buttonAnnulerPdv.setVisible(true);
            buttonAnnulerPdv.setText("Fermer");
            nomPdvInPut.setText(pdvItem.getNom());
            idPdvInPut.setText(pdvItem.getIdPdv());
            latitudePdvInPut.setText(pdvItem.getLatitude());
            longitudePdvInPut.setText(pdvItem.getLongitude());
            wilayaPdvInPut.setText(pdvItem.getWilaya());
            numPdvInPut.setText(pdvItem.getNumero());
            communePdvInPut.setText(pdvItem.getCommune());
            if(pdvItem.getCommercialPdv() != null){
                commPdvInPut.setValue(pdvItem.getCommercialPdv().getNom());
                idCommercial = pdvItem.getCommercialPdv().getIdComm();
            }
            journesPdvInPut.setValue(pdvItem.getJournees());
            if(pdvItem.getStatut().equals("0")){
                statutInactif.setSelected(true);
            }else{
                statutActif.setSelected(true);
            }

            nomPdvInPut.setEditable(false);
            idPdvInPut.setEditable(false);
            wilayaPdvInPut.setEditable(false);
            statutActif.setDisable(true);
            statutActif.setOpacity(1);
            statutInactif.setDisable(true);
            statutInactif.setOpacity(1);
            numPdvInPut.setEditable(false);
            communePdvInPut.setEditable(false);
            journesPdvInPut.setDisable(true);
            journesPdvInPut.setOpacity(1);
            commPdvInPut.setDisable(true);
            commPdvInPut.setOpacity(1);
            latitudePdvInPut.setEditable(false);
            longitudePdvInPut.setEditable(false);

        }
    }

    @FXML
    void mapClicked(MouseEvent event) {

        String url = "https://maps.google.com/?q=" + latitudePdvInPut.getText().toString() + "," + longitudePdvInPut.getText().toString();
        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            try {
                Desktop.getDesktop().browse(new URI(url));
            } catch (IOException | URISyntaxException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Desktop browsing is not supported on this platform.");
        }
    }



        String idCommercial = "-1";

    @FXML
    void annulerPdvClicked(ActionEvent event) {
        ((Stage) nomPdvInPut.getScene().getWindow()).close();
    }

    @FXML
    void initialize() {
        journesPdvInPut.setItems(FXCollections.observableArrayList(journesPdv));
        journesPdvInPut.setValue(journesPdv[0]);
        getCommerciaux();
        radioGroupe();
        commPdvInPut.getSelectionModel().selectedIndexProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number number, Number number2) {
                idCommercial = commerciauxItemArrayList.get((Integer) number2).getIdComm();
            }
        });

    }

    ArrayList<CommerciauxItem> commerciauxItemArrayList;
    ArrayList<String> commerciauxItemStringArrayList;

    public void getCommerciaux(){
        commerciauxItemArrayList = new ArrayList<>();
        commerciauxItemStringArrayList = new ArrayList<>();

    CloseableHttpClient httpclient = HttpClients.createDefault();

         try {
        HttpUriRequest httppost = RequestBuilder.post()
                .setUri(new URI("http://localhost/EasyVente/getCommerciaux.php"))
                .build();

        try (CloseableHttpResponse response = httpclient.execute(httppost)) {
            Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));

            String statut = (String) ((JSONObject) obj).get("statut");
            System.out.println("Statut est "+statut);
            if (statut.equals("success")) {
                JSONArray jsonArray = (JSONArray) ((JSONObject) obj).get("commerciaux");

                for (Object o : jsonArray) {
                    JSONObject jsonObject = (JSONObject) o;

                    commerciauxItemArrayList.add(new CommerciauxItem(jsonObject.get("Id").toString(),
                            jsonObject.get("IdComm").toString(),
                            jsonObject.get("Nom").toString(),
                            jsonObject.get("Numero").toString(),
                            jsonObject.get("Wilaya").toString(),
                            jsonObject.get("Statut").toString(),
                            jsonObject.get("DateCreation").toString()));
                    commerciauxItemStringArrayList.add(jsonObject.get("Nom").toString());

                }
            }

            response.close();

            commPdvInPut.setItems(FXCollections.observableArrayList(commerciauxItemStringArrayList));


        }
catch (IOException | ParseException e) {
    throw new RuntimeException(e);
}

         } catch (URISyntaxException e) {
             throw new RuntimeException(e);
         }

    }
}