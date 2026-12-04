package com.example.evodzprojet.Controllers;

import com.example.evodzprojet.Items.CommerciauxItem;
import com.example.evodzprojet.Items.PdvItem;
import com.example.evodzprojet.Session.User;
import com.jfoenix.controls.JFXButton;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;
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
import javafx.scene.control.ProgressBar;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import static com.example.evodzprojet.Session.User.Id;


public class EvoMainViewController {
    @FXML
    private Text commerciauxText;
    @FXML
    private Text pdvText;

    @FXML
    private Text seDeconnecterText;

    @FXML
    private Text visualisationText;
    @FXML
    private AnchorPane baniereCommerciaux;

    @FXML
    private AnchorPane baniereDeconnexion;

    @FXML
    private AnchorPane banierePdv;

    @FXML
    private JFXButton buttonHistoDroit;



    @FXML
    private JFXButton buttonHistoGauche;


    @FXML
    private AnchorPane baniereVisualisation;

    @FXML
    private JFXButton buttonPleinEcran;

    @FXML
    private JFXButton buttonRecherche;

    @FXML
    private VBox commerciauxContainer;

    @FXML
    private GridPane commerciauxGride;

    @FXML
    private Text dateJourText;

    @FXML
    private HBox bannerVisual;
    @FXML
    private VBox vboxGauche;

    @FXML
    private Text jourSemaineText;

    @FXML
    private VBox pdvContainer;

    @FXML
    private HBox visualisationGride;


    @FXML
    private ImageView photoUtilisateur;

    @FXML
    private Text pseudoUtilisateur;

    @FXML
    private ImageView logoVis;
    @FXML
    private VBox textBannerVis;
    @FXML
    private TextField rechrcheInPut;

    @FXML
    private VBox visualisationContainer;

    @FXML
    private GridPane pdvGride;

    @FXML
    private HBox volletCommerciaux;

    @FXML
    private HBox volletDeconnexion;

    @FXML
    private HBox volletPdv;

    @FXML
    private HBox volletVisualisation;

    @FXML
    private HBox bannerComm;

    @FXML
    private HBox bannerPdv;

    @FXML
    private ImageView imagePleinEcran;

    @FXML
    private ScrollPane visualisationScroll;

    @FXML
    private JFXButton buttonpageSuivante;

    @FXML
    private JFXButton buttonpagePrecedente;

    @FXML
    private Text numPagePdv;

    private ArrayList<CommerciauxItem> commerciauxItemArrayList;
    private ArrayList<PdvItem> pdvItemArrayList;


    public static LinkedHashMap<CommerciauxItem,ArrayList<PdvItem>> mapCommPdv = new LinkedHashMap<>();
    public static LinkedHashMap<CommerciauxItem,ArrayList<PdvItem>> mapCommPdvRech = new LinkedHashMap<>();



    private String getDateTime() {
        DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy",Locale.FRENCH);
        Date date = new Date();

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // Subtract the specified number of days
        calendar.add(Calendar.DAY_OF_YEAR, differenceJ);

        // Get the updated date
        Date newDate = calendar.getTime();
        return dateFormat.format(newDate);
    }

    private String getDateTimeDB() {
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd",Locale.FRENCH);
        Date date = new Date();

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // Subtract the specified number of days
        calendar.add(Calendar.DAY_OF_YEAR, differenceJ);

        // Get the updated date
        Date newDate = calendar.getTime();
        return dateFormat.format(newDate) + " 00:00:00";
    }

    private String getDayTime() {

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DATE, differenceJ);
      return  cal.getDisplayName(Calendar.DAY_OF_WEEK, Calendar.LONG, Locale.FRANCE).toUpperCase(Locale.ROOT); //jour de la semaine

    }

    int differenceJ= 0;



    @FXML
    void pleinEcranClicked(ActionEvent event) {

       if(vboxGauche.getPrefWidth()==180){
           changeSize(vboxGauche, 0);
           changeSizeB(bannerVisual,0);
           textBannerVis.setVisible(false);
           logoVis.setVisible(false);
           imagePleinEcran.setImage(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/icons8-shrink-down-64-removebg-preview.png"))));

       }else {
           changeSize(vboxGauche, 180);
           changeSizeB(bannerVisual,130);
           textBannerVis.setVisible(true);
           logoVis.setVisible(true);
           imagePleinEcran.setImage(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/icons8-fullscreen-64-removebg-preview.png"))));


       }
    }

        @FXML
        void histiDroitClicked(ActionEvent event) {
            differenceJ++;
            getVisualisationData();
        }

        @FXML
        void histoGaucheClicked(ActionEvent event) {
            differenceJ --;
            getVisualisationData();
        }

    int itemsPerPage = 12;      // Number of items to display per page
    int currentPage = 0;

    @FXML
    void pagePrecedenteClicked(ActionEvent event) {
        if (currentPage > 0) {
            currentPage--;
            numPagePdv.setText("Page: "+String.valueOf(currentPage+1));
            fillPdvs(currentPage);
        }
    }

    @FXML
    void pageSuivanteClicked(ActionEvent event) {
        if (currentPage < (pdvItemArrayList.size() - 1) / itemsPerPage) {
            currentPage++;
            numPagePdv.setText("Page: "+String.valueOf(currentPage+1));
            fillPdvs(currentPage);
        }
    }





    public void changeSize(final VBox pane, double width) {
        Duration cycleDuration = Duration.millis(500);
        Timeline timeline = new Timeline(
                new KeyFrame(cycleDuration,
                        new KeyValue(pane.prefWidthProperty(), width, Interpolator.EASE_BOTH))
        );

        timeline.play();
    }
    public void changeSizeB(final HBox pane, double height ) {
        Duration cycleDuration = Duration.millis(500);
        Timeline timeline = new Timeline(
                new KeyFrame(cycleDuration,
                        new KeyValue(pane.prefHeightProperty(), height, Interpolator.EASE_BOTH))
        );

        timeline.play();
    }

    @FXML
    void rechrcheClicked(ActionEvent event) throws URISyntaxException {
        mapCommPdvRech=new LinkedHashMap<>();
        ArrayList<PdvItem> pdvItem=new ArrayList<>() ;
        ArrayList<PdvItem> pdvItemRech=new ArrayList<>() ;

        if(rechrcheInPut.getText().isEmpty()){
            getVisualisationData();
        }else{
            visualisationGride.getChildren().clear();
            for(CommerciauxItem comm: mapCommPdv.keySet()){

                pdvItem=mapCommPdv.get(comm);
                for(int i=0;i<pdvItem.size();i++){
                    if(pdvItem.get(i).getNom().toLowerCase().contains(rechrcheInPut.getText().toLowerCase())||pdvItem.get(i).getIdPdv().toLowerCase().contains(rechrcheInPut.getText().toLowerCase())){
                        pdvItemRech.add(pdvItem.get(i));
                        mapCommPdvRech.put(comm,pdvItemRech);
                    }

                }

               // if(comm.getNom().contains(rechrcheInPut.getText())){
                    //mapCommPdvRech.put(comm,mapCommPdv.get(comm));}



        }
            {


                try {
                    for (  CommerciauxItem comm: mapCommPdvRech.keySet()) {
                        //completer le moule
                        FXMLLoader fxmlLoader = new FXMLLoader();


                        fxmlLoader.setLocation(getClass().getResource("/com/example/evodzprojet/Views/Views/mouleCommVisualisation.fxml"));

                        VBox visualAnchor = fxmlLoader.load();
                        MouleCommVisualController visualItemController = fxmlLoader.getController();
                        visualItemController.setData(comm, mapCommPdvRech.get(comm), getDateTimeDB());





                        ContextMenu contextMenu = new ContextMenu();

                        MenuItem afficherVisualItem = new MenuItem("Profil de " + comm.getNom());
                        afficherVisualItem.setOnAction(new EventHandler<ActionEvent>() {

                            @Override
                            public void handle(ActionEvent event) {
                                try {
                                    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/evodzprojet/Views/Views/formulaireCommerciaux.fxml"));
                                    Parent parent = null;
                                    parent = fxmlLoader.load();
                                    Scene scene = new Scene(parent);
                                    Stage stage = new Stage();
                                    stage.initModality(Modality.APPLICATION_MODAL);
                                    stage.setTitle("Profil de " + comm.getNom());
                                    stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
                                    stage.setResizable(false);
                                    stage.setScene(scene);
                                    FormulaireCommController controller = fxmlLoader.getController();
                                    controller.setComm(EvoMainViewController.this, comm, "affichage");

                                    stage.show();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        });

                        MenuItem modifierCommItem = new MenuItem("Modifier le profil de " + comm.getNom());
                        modifierCommItem.setOnAction(new EventHandler<ActionEvent>() {

                            @Override
                            public void handle(ActionEvent event) {
                                try {
                                    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/evodzprojet/Views/Views/formulaireCommerciaux.fxml"));
                                    Parent parent = null;
                                    parent = fxmlLoader.load();
                                    Scene scene = new Scene(parent);
                                    Stage stage = new Stage();
                                    stage.initModality(Modality.APPLICATION_MODAL);
                                    stage.setTitle("Modifier le profil de " + comm.getNom());
                                    stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
                                    stage.setResizable(false);
                                    stage.setScene(scene);
                                    FormulaireCommController controller = fxmlLoader.getController();
                                    controller.setComm(EvoMainViewController.this, comm, "modification");

                                    stage.show();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        });

                        MenuItem supprimerItem = new MenuItem("Supprimer le profil de " + comm.getNom());
                        supprimerItem.setOnAction(new EventHandler<ActionEvent>() {

                            @Override
                            public void handle(ActionEvent event) {
                                Alert alert = new Alert(Alert.AlertType.WARNING);
                                Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
                                stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
                                alert.setTitle("Suppression du profil de " + comm.getNom());
                                alert.setHeaderText("Suppression du profil de " + comm.getNom());
                                alert.setContentText("Etes-vous sur de supprimer ce profil?");
                                alert.setResizable(false);
                                ButtonType annulerBtn = new ButtonType("Annuler");
                                ButtonType supprimerBtn = new ButtonType("Supprimer");

                                alert.getButtonTypes().clear();

                                alert.getButtonTypes().addAll(annulerBtn, supprimerBtn);

                                // option != null.
                                Optional<ButtonType> option = alert.showAndWait();

                                if (option.get() == annulerBtn) {
                                    alert.close();
                                } else if (option.get() == supprimerBtn) {
                                    //supprimer
                                    supprimerComm(comm.getId());
                                }
                            }
                        });

                        contextMenu.getItems().addAll( modifierCommItem, supprimerItem);


                        visualAnchor.setEffect(new DropShadow(10, Color.LIGHTGREY));

                        visualItemController.nomCommMoule.setOnMouseClicked(new EventHandler<MouseEvent>() {
                            @Override
                            public void handle(MouseEvent mouseEvent) {

                                System.out.println("clicked " + comm.getId());
                                if (comm.getId().equals("-1")) {
                                    try {
                                        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/evodzprojet/Views/Views/formulaireCommerciaux.fxml"));
                                        Parent parent = null;
                                        parent = fxmlLoader.load();
                                        Scene scene = new Scene(parent);
                                        Stage stage = new Stage();
                                        stage.initModality(Modality.APPLICATION_MODAL);
                                        stage.setTitle("Ajout d'un nouveau commercial");
                                        stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
                                        stage.setResizable(false);
                                        stage.setScene(scene);
                                        FormulaireCommController controller = fxmlLoader.getController();
                                        controller.setComm(EvoMainViewController.this, comm, "ajout");
                                        stage.show();
                                    } catch (IOException e) {
                                        e.printStackTrace();
                                    }
                                } else {
                                    contextMenu.show(visualItemController.nomCommMoule, mouseEvent.getScreenX(), mouseEvent.getScreenY());
                                }
                            }
                        });
                        visualisationGride.getChildren().add(visualAnchor);
                        //visualisationGride.add(visualAnchor, column++, row);
                        visualisationGride.setMargin(visualAnchor, new Insets(10));
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }





        }}


        @FXML
    void coomerciauxClicked(MouseEvent event) {

        visualisationContainer.setVisible(false);
        commerciauxContainer.setVisible(true);
        pdvContainer.setVisible(false);

        baniereVisualisation.setVisible(false);
        baniereCommerciaux.setVisible(true);
        banierePdv.setVisible(false);
        baniereDeconnexion.setVisible(false);

        commerciauxText.setFont(new Font("Segoe UI Semibold", 17));
        pdvText.setFont(new Font("System", 14));
        seDeconnecterText.setFont(new Font("System", 14));
        visualisationText.setFont(new Font("System", 14));
        setCommerciauxData();
        rechrcheInPut.setText("");
    }

    @FXML
    void deconnexionClicked(MouseEvent event) {
        Parent root;
        try {
            root =  FXMLLoader.load(getClass().getResource("/com/example/evodzprojet/Views/Views/authentificationView.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Easy Vente ");
            stage.setScene(new Scene(root, 900, 600));
            stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
            stage.show();
            // Hide this current window (if this is what you want)
            ((Node)(event.getSource())).getScene().getWindow().hide();
        }
        catch (IOException e) {
        }
    }

    @FXML
    void pdvClicked(MouseEvent event) {
        visualisationContainer.setVisible(false);
        commerciauxContainer.setVisible(false);
        pdvContainer.setVisible(true);

        baniereVisualisation.setVisible(false);
        baniereCommerciaux.setVisible(false);
        banierePdv.setVisible(true);
        baniereDeconnexion.setVisible(false);

        commerciauxText.setFont(new Font("System", 14));
        pdvText.setFont(new Font("Segoe UI Semibold", 17));
        seDeconnecterText.setFont(new Font("System", 14));
        visualisationText.setFont(new Font("System", 14));
        setPdvData();
        rechrcheInPut.setText("");
    }
    @FXML
    void visualisationClicked(MouseEvent event) {
        visualisationContainer.setVisible(true);
        commerciauxContainer.setVisible(false);
        pdvContainer.setVisible(false);

        baniereVisualisation.setVisible(true);
        baniereCommerciaux.setVisible(false);
        banierePdv.setVisible(false);
        baniereDeconnexion.setVisible(false);




        commerciauxText.setFont(new Font("System", 14));
        pdvText.setFont(new Font("System", 14));
        seDeconnecterText.setFont(new Font("System", 14));
        visualisationText.setFont(new Font("Segoe UI Semibold", 17));
        differenceJ = 0;
        getVisualisationData();
    }



    void getVisualisationData() {
        dateJourText.setText(getDateTime());
        jourSemaineText.setText(getDayTime());

        visualisationGride.getChildren().clear();

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                mapCommPdv = new LinkedHashMap<>();
                CloseableHttpClient httpclient = HttpClients.createDefault();

                try {
                    HttpUriRequest httppost = RequestBuilder.post()
                            .setUri(new URI("http://localhost/EasyVente/getVisualisation.php"))
                            .addParameter("Journee", getDayTime().toLowerCase(Locale.ROOT))
                            .addParameter("Date", getDateTimeDB())
                            .build();

                    try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                        Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));
                        String statut = (String) ((JSONObject) obj).get("statut");
                        if (statut.equals("success")) {
                            JSONArray jsonArray = (JSONArray) ((JSONObject) obj).get("visualisation");

                            for (Object o : jsonArray) {
                                JSONObject jsonObject = (JSONObject) o;

                                CommerciauxItem item = new CommerciauxItem(
                                        jsonObject.get("Id").toString(),
                                        jsonObject.get("IdComm").toString(),
                                        jsonObject.get("Nom").toString(),
                                        jsonObject.get("Numero").toString(),
                                        jsonObject.get("Wilaya").toString(),
                                        jsonObject.get("Statut").toString(),
                                        jsonObject.get("DateCreation").toString()
                                );

                                ArrayList<PdvItem> pdvItems = new ArrayList<>();
                                JSONArray pdvArray = (JSONArray) jsonObject.get("pdv");

                                for (Object o1 : pdvArray) {
                                    JSONObject jsonObject1 = (JSONObject) o1;
                                    PdvItem pdvItem = new PdvItem(
                                            jsonObject1.get("Id").toString(),
                                            jsonObject1.get("IdPdv").toString(),
                                            jsonObject1.get("Nom").toString(),
                                            jsonObject1.get("Numero").toString(),
                                            jsonObject1.get("Wilaya").toString(),
                                            jsonObject1.get("Commune").toString(),
                                            jsonObject1.get("Statut").toString(),
                                            jsonObject1.get("Journee").toString(),
                                            item,
                                            jsonObject1.get("StatutPaiement").toString(),
                                            jsonObject1.get("Longitude").toString(),
                                            jsonObject1.get("Latitude").toString()
                                    );
                                    pdvItems.add(jsonObject1.get("StatutPaiement").equals("0") ? 0 : pdvItems.size(), pdvItem);
                                }

                                mapCommPdv.put(item, pdvItems);
                            }
                        }
                    }
                } catch (URISyntaxException | IOException | ParseException e) {
                    throw new RuntimeException(e);
                }
                return null;
            }
        };

        task.setOnSucceeded(event -> {
            Platform.runLater(() -> {
                for (CommerciauxItem comm : mapCommPdv.keySet()) {
                    try {
                        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/evodzprojet/Views/Views/mouleCommVisualisation.fxml"));
                        VBox visualAnchor = fxmlLoader.load();
                        MouleCommVisualController visualItemController = fxmlLoader.getController();
                        visualItemController.setData(comm, mapCommPdv.get(comm), getDateTimeDB());

                        // Set context menu actions here
                        MenuItem afficherVisualItem = new MenuItem("Profil de " + comm.getNom());
                        afficherVisualItem.setOnAction(event1 -> showProfilDialog(comm, "affichage"));

                        MenuItem modifierCommItem = new MenuItem("Modifier le profil de " + comm.getNom());
                        modifierCommItem.setOnAction(event1 -> showProfilDialog(comm, "modification"));

                        MenuItem supprimerItem = new MenuItem("Supprimer le profil de " + comm.getNom());
                        supprimerItem.setOnAction(event1 -> {
                            supprimerComm(comm.getId());
                        });

                        // Set other context menu items as needed

                        ContextMenu contextMenu = new ContextMenu();
                        contextMenu.getItems().addAll(afficherVisualItem, modifierCommItem, supprimerItem);

                        visualAnchor.setEffect(new DropShadow(10, Color.LIGHTGREY));
                        visualItemController.nomCommMoule.setOnMouseClicked(mouseEvent -> showProfilDialog(comm, "affichage"));
                        visualisationGride.getChildren().add(visualAnchor);
                        HBox.setMargin(visualAnchor, new Insets(10));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        });

        new Thread(task).start();
    }

    private void showProfilDialog(CommerciauxItem comm, String mode) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/evodzprojet/Views/Views/formulaireCommerciaux.fxml"));
            Parent parent = fxmlLoader.load();
            Scene scene = new Scene(parent);
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(mode.equals("affichage") ? "Profil de " + comm.getNom() : "Modifier le profil de " + comm.getNom());
            stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
            stage.setResizable(false);
            stage.setScene(scene);
            FormulaireCommController controller = fxmlLoader.getController();
            controller.setComm(EvoMainViewController.this, comm, mode);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    void setCommerciauxData() {
        commerciauxItemArrayList = new ArrayList<>();
        commerciauxGride.getChildren().clear();
        commerciauxItemArrayList.add(0, new CommerciauxItem("-1", "-1", "", "", "", "", ""));

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                CloseableHttpClient httpclient = HttpClients.createDefault();

                try {
                    HttpUriRequest httppost = RequestBuilder.post()
                            .setUri(new URI("http://localhost/EasyVente/getCommerciaux.php"))
                            .build();

                    try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                        Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));
                        String statut = (String) ((JSONObject) obj).get("statut");
                        if (statut.equals("success")) {
                            JSONArray jsonArray = (JSONArray) ((JSONObject) obj).get("commerciaux");

                            for (Object o : jsonArray) {
                                JSONObject jsonObject = (JSONObject) o;
                                CommerciauxItem commItem = new CommerciauxItem(
                                        jsonObject.get("Id").toString(),
                                        jsonObject.get("IdComm").toString(),
                                        jsonObject.get("Nom").toString(),
                                        jsonObject.get("Numero").toString(),
                                        jsonObject.get("Wilaya").toString(),
                                        jsonObject.get("Statut").toString(),
                                        jsonObject.get("DateCreation").toString()
                                );
                                commerciauxItemArrayList.add(commItem);
                            }
                        }
                    }
                } catch (URISyntaxException | IOException | ParseException e) {
                    throw new RuntimeException(e);
                }
                return null;
            }
        };

        task.setOnSucceeded(event -> {
            Platform.runLater(() -> {
                int row = 1;
                int column = 0;
                for (CommerciauxItem comm : commerciauxItemArrayList) {
                    try {
                        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/evodzprojet/Views/Views/mouleCommComm.fxml"));
                        AnchorPane commAnchor = fxmlLoader.load();
                        mouleCommCommController commItemController = fxmlLoader.getController();
                        commItemController.setData(comm);

                        ContextMenu contextMenu = new ContextMenu();
                        if (!comm.getId().equals("-1")) {
                            MenuItem afficherCommItem = new MenuItem("Profil de " + comm.getNom());
                            afficherCommItem.setOnAction(event1 -> showProfilDialog(comm, "affichage"));

                            MenuItem modifierCommItem = new MenuItem("Modifier le profil de " + comm.getNom());
                            modifierCommItem.setOnAction(event1 -> showProfilDialog(comm, "modification"));

                            MenuItem supprimerItem = new MenuItem("Supprimer le profil de " + comm.getNom());
                            supprimerItem.setOnAction(event1 -> {
                                supprimerComm(comm.getId());
                            });

                            contextMenu.getItems().addAll(modifierCommItem, supprimerItem);
                        }

                        commAnchor.setEffect(new DropShadow(10, Color.LIGHTGREY));
                        commAnchor.setOnMouseClicked(mouseEvent -> {
                            if (comm.getId().equals("-1")) {
                                showProfilDialog(comm, "ajout");
                            } else {
                                contextMenu.show(commAnchor, mouseEvent.getScreenX(), mouseEvent.getScreenY());
                            }
                        });

                        commerciauxGride.add(commAnchor, column++, row);
                        if (column == 4) {
                            column = 0;
                            ++row;
                        }
                        GridPane.setMargin(commAnchor, new Insets(10));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        });

        new Thread(task).start();
    }



         void supprimerComm(String idComm){
           Thread t = new Thread(() -> {
                CloseableHttpClient httpclient = HttpClients.createDefault();

                try {
                    HttpUriRequest httppost = RequestBuilder.post()
                            .setUri(new URI("http://localhost/EasyVente/deleteCommerciaux.php"))
                            .addParameter("IdCommercial", idComm)
                            .build();

                    try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                        Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));

                        String statut = (String) ((JSONObject) obj).get("statut");
                        Platform.runLater(() -> {
                            if (statut.equals("success")) {
                                setCommerciauxData();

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
                    System.out.println("suppression impossible trouvé "+e);

                }

            });
            t.start();
        }



    private void showProfilPdvDialog(PdvItem pdv, String mode) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/evodzprojet/Views/Views/formulairePdv.fxml"));
            Parent parent = fxmlLoader.load();
            Scene scene = new Scene(parent);
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(mode.equals("affichage") ? "Profil de " + pdv.getNom() : "Modifier le profil de " + pdv.getNom());
            stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
            stage.setResizable(false);
            stage.setScene(scene);
            FormulairePdvController controller = fxmlLoader.getController();
            controller.setPdv(EvoMainViewController.this, pdv, mode);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setPdvData() {
        currentPage = 0;
        numPagePdv.setText("Page: "+String.valueOf(currentPage+1));
        pdvItemArrayList = new ArrayList<>();
        pdvGride.getChildren().clear();
        pdvItemArrayList.add(new PdvItem("-1", "-1", "", "", "", "", "", "", null, "", "", ""));

        Task<Void> pdvDataTask = new Task<>() {
            @Override
            protected Void call() throws Exception {
                try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
                    HttpUriRequest httppost = RequestBuilder.post()
                            .setUri(new URI("http://localhost/EasyVente/getPdv.php"))
                            .build();

                    try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                        JSONObject obj = (JSONObject) new JSONParser().parse(EntityUtils.toString(response.getEntity()));
                        String statut = (String) obj.get("statut");
                        System.out.println("Statut est " + statut);

                        if ("success".equals(statut)) {
                            JSONArray jsonArray = (JSONArray) obj.get("pdv");

                            for (Object o : jsonArray) {
                                JSONObject jsonObject = (JSONObject) o;
                                CommerciauxItem commerciauxItem = null;
                                JSONObject jsonObject1 = (JSONObject) jsonObject.get("commercial");
                                if (jsonObject1 != null) {
                                    commerciauxItem = new CommerciauxItem(
                                            jsonObject1.get("Id").toString(),
                                            jsonObject1.get("IdComm").toString(),
                                            jsonObject1.get("Nom").toString(),
                                            jsonObject1.get("Numero").toString(),
                                            jsonObject1.get("Wilaya").toString(),
                                            jsonObject1.get("Statut").toString(),
                                            jsonObject1.get("DateCreation").toString()
                                    );
                                }
                                pdvItemArrayList.add(new PdvItem(
                                        jsonObject.get("Id").toString(),
                                        jsonObject.get("IdPdv").toString(),
                                        jsonObject.get("Nom").toString(),
                                        jsonObject.get("Numero").toString(),
                                        jsonObject.get("Wilaya").toString(),
                                        jsonObject.get("Commune").toString(),
                                        jsonObject.get("Statut").toString(),
                                        jsonObject.get("Journee").toString(),
                                        commerciauxItem,
                                        jsonObject.get("DateCreation").toString(),
                                        jsonObject.get("Longitude").toString(),
                                        jsonObject.get("Latitude").toString()
                                ));
                            }
                        }
                    } catch (IOException | ParseException e) {
                        throw new RuntimeException(e);
                    }
                } catch (URISyntaxException | IOException e) {
                    throw new RuntimeException(e);
                }
                return null;
            }
        };

        pdvDataTask.setOnSucceeded(event -> {
            fillPdvs(currentPage);
        });

        new Thread(pdvDataTask).start();
    }

    public void fillPdvs(int page){
    // Clear pdvGride if needed
            pdvGride.getChildren().clear();

        int startIndex = page * itemsPerPage;
        int endIndex = Math.min(startIndex + itemsPerPage, pdvItemArrayList.size());


        // Update UI with the fetched data (use pdvItemArrayList)
    int row = 1;
    int column = 0;
            try {
                for (int i = startIndex; i < endIndex; i++) {
                    PdvItem pdv = pdvItemArrayList.get(i);
            //completer le moule
            FXMLLoader fxmlLoader = new FXMLLoader();
            fxmlLoader.setLocation(getClass().getResource("/com/example/evodzprojet/Views/Views/moulePdvPdv.fxml"));
            AnchorPane pdvAnchor = fxmlLoader.load();
            moulePdvPdvController pdvItemController = fxmlLoader.getController();
            pdvItemController.setData(pdv);

            if (column == 4) {
                column = 0;
                ++row;
            }

            ContextMenu contextMenu = new ContextMenu();

            MenuItem afficherPdvItem = new MenuItem("Profil de " + pdv.getNom());
            afficherPdvItem.setOnAction(event1 -> showProfilPdvDialog(pdv, "affichage"));


            MenuItem modifierPdvItem = new MenuItem("Modifier le profil de " + pdv.getNom());
            modifierPdvItem.setOnAction(event1 -> showProfilPdvDialog(pdv, "modification"));


            MenuItem supprimerItem = new MenuItem("Supprimer le profil de " + pdv.getNom());
            supprimerItem.setOnAction(event1 -> {
                supprimerPdv(pdv.getId());
            });

            contextMenu.getItems().addAll(modifierPdvItem, supprimerItem);

            pdvAnchor.setEffect(new DropShadow(10, Color.LIGHTGREY));

            pdvAnchor.setOnMouseClicked(mouseEvent -> {
                System.out.println("clicked " + pdv.getId());
                if (pdv.getId().equals("-1")) {
                    showProfilPdvDialog(pdv, "ajout");

                } else {
                    contextMenu.show(pdvAnchor, mouseEvent.getScreenX(), mouseEvent.getScreenY());
                }
            });

            pdvGride.add(pdvAnchor, column++, row);
            GridPane.setMargin(pdvAnchor, new Insets(10));
        }
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
}


     void supprimerPdv(String idPdv){
         Thread t = new Thread(() -> {
             CloseableHttpClient httpclient = HttpClients.createDefault();

             try {
                 HttpUriRequest httppost = RequestBuilder.post()
                         .setUri(new URI("http://localhost/EasyVente/deletePdv.php"))
                         .addParameter("IdPdv", idPdv)
                         .build();

                 try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                     Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));

                     String statut = (String) ((JSONObject) obj).get("statut");
                     Platform.runLater(() -> {
                         if (statut.equals("success")) {
                             setPdvData();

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
                 System.out.println("suppression impossible trouvé "+e);

             }

         });
         t.start();
     }



    @FXML
    void initialize() {

    //initialisation de la vue
        visualisationContainer.setVisible(true);
        commerciauxContainer.setVisible(false);
        pdvContainer.setVisible(false);

        baniereVisualisation.setVisible(true);
        baniereCommerciaux.setVisible(false);
        banierePdv.setVisible(false);
        baniereDeconnexion.setVisible(false);

        commerciauxText.setFont(new Font("System", 14));
        pdvText.setFont(new Font("System", 14));
        seDeconnecterText.setFont(new Font("System", 14));
        visualisationText.setFont(new Font("Segoe UI Semibold", 17));

        //-----------------------------------------------------------
        DoubleProperty viewportHeightProperty = new SimpleDoubleProperty();

        visualisationScroll.viewportBoundsProperty().addListener((observable, oldValue, newValue) -> {
            viewportHeightProperty.set(newValue.getHeight());
        });

        visualisationGride.prefHeightProperty().bind(viewportHeightProperty);
        visualisationGride.maxHeightProperty().bind(viewportHeightProperty);

        getVisualisationData();

    }
}
