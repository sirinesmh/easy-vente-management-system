package com.example.evodzprojet.Controllers;

import com.example.evodzprojet.Items.CommerciauxItem;
import com.example.evodzprojet.Items.PdvItem;
import com.jfoenix.controls.JFXRippler;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.text.Text;

public class moulePdvPdvController {
    @FXML
    private Text idPdv;

    @FXML
    private Text nomPdv;

    @FXML
    private ImageView photoPdv;

    @FXML
    private VBox vBoxAjoutPdv;

    @FXML
    private VBox vBoxViewPdv;

    @FXML
    private Text numPdv;
    @FXML
    private AnchorPane baseContainer;


    public void setData(PdvItem pdvItem){

        if (pdvItem.getId().equals("-1")){
            vBoxAjoutPdv.setVisible(true);
            vBoxViewPdv.setVisible(false);

        } else {
            vBoxAjoutPdv.setVisible(false);
            vBoxViewPdv.setVisible(true);

            nomPdv.setText(pdvItem.getNom());
            idPdv.setText(pdvItem.getIdPdv());
            numPdv.setText(pdvItem.getNumero());


            photoPdv.setImage(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/ic_user_light.png"))));

           /* if (employeItem.getUrlPhotoEmploye() != null && !commItem.getUrlPhotoEmploye().equals("-1")) {
                Image image = new Image(employeItem.getUrlPhotoEmploye(), true);
                image.progressProperty().addListener(new ChangeListener<Number>() {
                    @Override
                    public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                        System.out.println("Progress: " + Math.rint(newValue.doubleValue() * 100) + "%");
                    }
                });
                imageEmploye.setImage(image);
            }*/

        }

        JFXRippler rippler = new JFXRippler(vBoxViewPdv);
        JFXRippler rippler1 = new JFXRippler(vBoxAjoutPdv);

        rippler.setRipplerFill(Paint.valueOf("#b77ddb"));
        rippler1.setRipplerFill(Paint.valueOf("#b77ddb"));

        baseContainer.getChildren().add(rippler);
        baseContainer.getChildren().add(rippler1);

    }
}
