package com.example.evodzprojet.Controllers;

import com.example.evodzprojet.Items.CommerciauxItem;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXToggleButton;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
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

public class FormulaireCommController {


    @FXML
    private JFXButton buttonAjoutComm;

    @FXML
    private JFXButton buttonAnnulerComm;

    @FXML
    private TextField idCommInPut;

    @FXML
    private TextField nomCommInPut;

    @FXML
    private TextField numCommInPut;

    @FXML
    private JFXRadioButton statutActif;

    @FXML
    private JFXRadioButton statutInactif;

    @FXML
    private TextField wilayaCommInPut;


  public void radioGroupe(){

     /* f.selectedProperty().addListener(new ChangeListener<Boolean>() {
          @Override
          public void changed(ObservableValue<? extends Boolean> obs, Boolean wasPreviouslySelected, Boolean isNowSelected) {
              if (isNowSelected) {
                  d.setSelected(false);
              } else {
                  d.setSelected(true);
              }
          }
      });*/

      ToggleGroup toggleGroup = new ToggleGroup();

      statutInactif.setToggleGroup(toggleGroup);
      statutActif.setToggleGroup(toggleGroup);

  }




    private CommerciauxItem commItem = new CommerciauxItem("","","","","","","");
    private String typeClick = "ajout";
    private EvoMainViewController evoMainViewMainController;
    @FXML
    void ajoutCommClicked(ActionEvent event) {
        if (nomCommInPut.getText().isEmpty()
                || idCommInPut.getText().isEmpty()){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Veuillez remplir tous les champs");
            alert.showAndWait();
        } else {
            if (typeClick.equals("ajout")) {
                Thread t = new Thread(() -> {
                    CloseableHttpClient httpclient = HttpClients.createDefault();

                    try {
                        HttpUriRequest httppost = RequestBuilder.post()
                                .setUri(new URI("http://localhost/EasyVente/addCommerciaux.php"))
                                .addParameter("IdComm", idCommInPut.getText().toString())
                                .addParameter("Nom", nomCommInPut.getText().toString())
                                .addParameter("Numero", numCommInPut.getText().toString())
                                .addParameter("Wilaya", wilayaCommInPut.getText().toString())
                                .addParameter("Statut", statutActif.isSelected() ? "1":"0")



                                .build();

                        try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                            Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));

                            String statut = (String) ((JSONObject) obj).get("statut");
                            Platform.runLater(() -> {
                                if (statut.equals("success")) {
                                    evoMainViewMainController.setCommerciauxData();
                                    ((Stage) nomCommInPut.getScene().getWindow()).close();
                                } else {
                                    System.out.println("NON");
                                }
                                try {
                                    response.close();
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            });

                        }
                    } catch (URISyntaxException | IOException | ParseException e) {
                        System.out.println("Ajout impossible trouvé "+e);

                    }

                });
                t.start();
            }else{
                Thread t = new Thread(() -> {
                    CloseableHttpClient httpclient = HttpClients.createDefault();

                    try {
                        HttpUriRequest httppost = RequestBuilder.post()
                                .setUri(new URI("http://localhost/EasyVente/updateCommercial.php"))
                                .addParameter("Id", commItem.getId())
                                .addParameter("IdComm", idCommInPut.getText().toString())
                                .addParameter("Nom", nomCommInPut.getText().toString())
                                .addParameter("Numero", numCommInPut.getText().toString())
                                .addParameter("Wilaya", wilayaCommInPut.getText().toString())
                                .addParameter("Statut", statutActif.isSelected() ? "1":"0")



                                .build();

                        try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                            Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));

                            String statut = (String) ((JSONObject) obj).get("statut");
                            Platform.runLater(() -> {
                                if (statut.equals("success")) {
                                    evoMainViewMainController.setCommerciauxData();
                                    ((Stage) nomCommInPut.getScene().getWindow()).close();
                                } else {
                                    System.out.println("NON");
                                }
                                try {
                                    response.close();
                                } catch (IOException e) {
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

    void setComm(EvoMainViewController evoMainViewController, CommerciauxItem commItem, String typeClick){
        this.evoMainViewMainController = evoMainViewController;
        this.commItem = commItem;
        this.typeClick = typeClick;
        if (typeClick.equals("ajout")) {
            buttonAjoutComm.setText("Ajouter");
        } else if (typeClick.equals("modification")){
            buttonAjoutComm.setText("Modifier");
            nomCommInPut.setText(commItem.getNom());
            idCommInPut.setText(commItem.getIdComm());
            wilayaCommInPut.setText(commItem.getWilaya());
            numCommInPut.setText(commItem.getNumero());

            if(commItem.getStatut().equals("1")){
                statutActif.setSelected(true);
            }else{
                statutInactif.setSelected(true);
            }
        } else if (typeClick.equals("affichage")){
            buttonAjoutComm.setVisible(false);
            buttonAnnulerComm.setVisible(true);
            buttonAnnulerComm.setText("Fermer");
            nomCommInPut.setText(commItem.getNom());
            idCommInPut.setText(commItem.getIdComm());
            wilayaCommInPut.setText(commItem.getWilaya());
            numCommInPut.setText(commItem.getNumero());

            if(commItem.getStatut().equals("1")){
                statutActif.setSelected(true);
            }else{
                statutInactif.setSelected(true);
            }

            nomCommInPut.setEditable(false);
            idCommInPut.setEditable(false);
            wilayaCommInPut.setEditable(false);
            statutActif.setDisable(true);
            statutActif.setOpacity(1);
            statutInactif.setDisable(true);
            statutInactif.setOpacity(1);
            numCommInPut.setEditable(false);


        }
    }

    @FXML
    void annulerCommClicked(ActionEvent event) {
        ((Stage) nomCommInPut.getScene().getWindow()).close();

    }

    @FXML
    void initialize() {

radioGroupe();
    }
}
