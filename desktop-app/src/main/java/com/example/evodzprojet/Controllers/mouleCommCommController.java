package com.example.evodzprojet.Controllers;

import com.example.evodzprojet.Items.CommerciauxItem;
import com.jfoenix.controls.JFXRippler;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.text.Text;

public class mouleCommCommController {

    @FXML
    private AnchorPane baseContainer;

    @FXML
    private Text nomCommComm;

    @FXML
    private ImageView photoCommComm;

    @FXML
    private VBox vBoxAjoutComm;

    @FXML
    private VBox vBoxViewComm;


    public void setData(CommerciauxItem commItem){

        if (commItem.getId().equals("-1")){
            vBoxAjoutComm.setVisible(true);
            vBoxViewComm.setVisible(false);

        } else {
            vBoxAjoutComm.setVisible(false);
            vBoxViewComm.setVisible(true);

            nomCommComm.setText(commItem.getNom());



            photoCommComm.setImage(new Image(String.valueOf(getClass().getResource("/com/example/evodzprojet/Views/icons/ic_user_light.png"))));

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

        JFXRippler rippler = new JFXRippler(vBoxViewComm);
        JFXRippler rippler1 = new JFXRippler(vBoxAjoutComm);

        rippler.setRipplerFill(Paint.valueOf("#b77ddb"));
        rippler1.setRipplerFill(Paint.valueOf("#b77ddb"));

        baseContainer.getChildren().add(rippler);
        baseContainer.getChildren().add(rippler1);

    }

    @FXML
    void initialize() {}
}
