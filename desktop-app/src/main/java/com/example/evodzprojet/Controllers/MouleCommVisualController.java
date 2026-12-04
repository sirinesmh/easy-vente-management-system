package com.example.evodzprojet.Controllers;

import com.example.evodzprojet.Items.CommerciauxItem;
import com.example.evodzprojet.Items.PdvItem;
import com.jfoenix.controls.JFXRippler;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

public class MouleCommVisualController {


    @FXML
    public Text nomCommMoule;

    @FXML
    private VBox vboxMoulComm;


    @FXML
    private VBox baseContainer;


    @FXML
    private Text wilayaComm;





    void setPdvData(ArrayList<PdvItem> pdvIteArrayList, String date) {
        //initialisation

        vboxMoulComm.getChildren().clear();
        //pdvItemArrayList.add(0, new PdvItem("-1","-1","","","","","","","",""));



        //API base de donnees


        try {






            //remplir le scrollPane
            {
                try {
                    for (PdvItem pdv : pdvIteArrayList) {
                        //completer le moule
                        FXMLLoader fxmlLoader = new FXMLLoader();


                        fxmlLoader.setLocation(getClass().getResource("/com/example/evodzprojet/Views/Views/interieurMoulVisualisation.fxml"));

                        AnchorPane pdvAnchor = fxmlLoader.load();
                        InterMouleVisualController interItemController = fxmlLoader.getController();
                        interItemController.setData(pdv, date);


                        ContextMenu contextMenu = new ContextMenu();

                        MenuItem afficherPdvItem = new MenuItem("Profil de " + pdv.getNom());
                        afficherPdvItem.setOnAction(new EventHandler<ActionEvent>() {

                            @Override
                            public void handle(ActionEvent event) {
                                try {
                                    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/evodzprojet/Views/Views/formulairePdv.fxml"));
                                    Parent parent = null;
                                    parent = fxmlLoader.load();
                                    Scene scene = new Scene(parent);
                                    Stage stage = new Stage();
                                    stage.initModality(Modality.APPLICATION_MODAL);
                                    stage.setTitle("Profil de " + pdv.getNom());
                                    stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
                                    stage.setResizable(false);
                                    stage.setFullScreen(false);
                                    stage.setScene(scene);
                                    FormulairePdvController controller = fxmlLoader.getController();
                                    controller.setPdvV(MouleCommVisualController.this,pdv , "affichage");

                                    stage.show();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        });

                        MenuItem modifierPdvItem = new MenuItem("Modifier le profil de " + pdv.getNom());
                        modifierPdvItem.setOnAction(new EventHandler<ActionEvent>() {

                            @Override
                            public void handle(ActionEvent event) {
                                try {
                                    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/evodzprojet/Views/Views/formulairePdv.fxml"));
                                    Parent parent = null;
                                    parent = fxmlLoader.load();
                                    Scene scene = new Scene(parent);
                                    Stage stage = new Stage();
                                    stage.initModality(Modality.APPLICATION_MODAL);
                                    stage.setTitle("Modifier le profil de " + pdv.getNom());
                                    stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
                                    stage.setResizable(false);
                                    stage.setFullScreen(false);
                                    stage.setScene(scene);
                                    FormulairePdvController controller = fxmlLoader.getController();
                                    controller.setPdvV(MouleCommVisualController.this, pdv, "modification");

                                    stage.show();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        });

                        MenuItem supprimerItem = new MenuItem("Supprimer le profil de " + pdv.getNom());
                        supprimerItem.setOnAction(new EventHandler<ActionEvent>() {

                            @Override
                            public void handle(ActionEvent event) {
                                Alert alert = new Alert(Alert.AlertType.WARNING);
                                Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
                                stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
                                alert.setTitle("Suppression du profil de " + pdv.getNom());
                                alert.setHeaderText("Suppression du profil de " + pdv.getNom());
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
                                    supprimerComm(pdv.getId());
                                }
                            }
                        });

                        contextMenu.getItems().addAll( modifierPdvItem);


                        pdvAnchor.setEffect(new DropShadow(10, Color.LIGHTGREY));

                        interItemController.pdvInfo.setOnMouseClicked(new EventHandler<MouseEvent>() {
                            @Override
                            public void handle(MouseEvent mouseEvent) {

                                try {
                                    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/evodzprojet/Views/Views/formulairePdv.fxml"));
                                    Parent parent = null;
                                    parent = fxmlLoader.load();
                                    Scene scene = new Scene(parent);
                                    Stage stage = new Stage();
                                    stage.initModality(Modality.APPLICATION_MODAL);
                                    stage.setTitle("Profil de " + pdv.getNom());
                                    stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/téléchargement-modified.png"))));
                                    stage.setResizable(false);
                                    stage.setFullScreen(false);
                                    stage.setScene(scene);
                                    FormulairePdvController controller = fxmlLoader.getController();
                                    controller.setPdvV(MouleCommVisualController.this,pdv , "affichage");

                                    stage.show();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }

                            }
                        });
                        vboxMoulComm.getChildren().add(pdvAnchor);
                        //employesGrid.add(employeAnchor, column++, row);
                        vboxMoulComm.setMargin(pdvAnchor, new Insets(10));
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

        } finally {

        }
    }
    public void setData(CommerciauxItem commItem, ArrayList<PdvItem> pdvItem, String date) {

        nomCommMoule.setText(commItem.getNom());
        wilayaComm.setText(commItem.getWilaya());


        /*JFXRippler rippler = new JFXRippler(baseContainer);

        rippler.setRipplerFill(Paint.valueOf("#b77ddb"));

        baseContainer.getChildren().add(rippler);*/

        setPdvData(pdvItem, date);
    }
    void supprimerComm(String idPdv){}

    @FXML
    void initialize() {

    }
}
