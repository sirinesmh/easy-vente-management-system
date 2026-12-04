package com.example.evodzprojet.Controllers;

import com.example.evodzprojet.Items.CommerciauxItem;
import com.example.evodzprojet.Items.PdvItem;
import com.example.evodzprojet.Session.User;
import com.jfoenix.controls.JFXRippler;
import javafx.animation.Animation;
import javafx.animation.FillTransition;
import javafx.animation.Interpolator;
import javafx.animation.Transition;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.util.Duration;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.methods.RequestBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class InterMouleVisualController {

    @FXML
    private Text idPdvCommVisualisation;

    @FXML
    private HBox hboxBase;

    @FXML
    private AnchorPane imageStatutPayement;

    @FXML
    private Text nomPdvCommVisualisation;
    @FXML
    private AnchorPane baseContainer;

    @FXML
    public VBox pdvInfo;


    public  void AnimateBackgroundColor(AnchorPane control, Color fromColor,Color toColor,int duration)
    {

        Rectangle rect = new Rectangle();
        rect.setFill(fromColor);

        FillTransition tr = new FillTransition();
        tr.setShape(rect);
        tr.setDuration(Duration.millis(duration));
        tr.setFromValue(fromColor);
        tr.setToValue(toColor);

        tr.setInterpolator(new Interpolator() {
            @Override
            protected double curve(double t) {
                control.setBackground(new Background(new BackgroundFill(rect.getFill(), new CornerRadii(15), Insets.EMPTY)));
                return t;
            }
        });

        tr.play();
    }

    public void setData(PdvItem pdvItem, String date) {

        nomPdvCommVisualisation.setText(pdvItem.getNom());
        idPdvCommVisualisation.setText(pdvItem.getIdPdv());

        JFXRippler rippler = new JFXRippler(hboxBase);

        rippler.setRipplerFill(Paint.valueOf("#b77ddb"));

        baseContainer.getChildren().add(rippler);

        if(pdvItem.getStatutPaiement().equals("1")){
            imageStatutPayement.setStyle(" -fx-background-color: #008000;-fx-background-radius:15;");
        } else {
            imageStatutPayement.setStyle(" -fx-background-color: #ff0000;-fx-background-radius:15;");
        }


        imageStatutPayement.addEventHandler(MouseEvent.MOUSE_CLICKED, new EventHandler<MouseEvent>() {

            @Override
            public void handle(MouseEvent event) {
                if(pdvItem.getStatutPaiement().equals("1")){
                    pdvItem.setStatutPaiement("0");
                    imageStatutPayement.setStyle(" -fx-background-color: #ff0000;-fx-background-radius:15;");

                    //AnimateBackgroundColor(imageStatutPayement,Color.GREEN,Color.RED,750);
                    supprimerPaiement(pdvItem.getId(), pdvItem.getCommercialPdv().getId(), date);
                } else {
                    pdvItem.setStatutPaiement("1");
                    imageStatutPayement.setStyle(" -fx-background-color: #008000;-fx-background-radius:15;");
                    //AnimateBackgroundColor(imageStatutPayement,Color.RED,Color.GREEN,750);
                    ajouterPaiement(pdvItem.getId(), pdvItem.getCommercialPdv().getId(), date);

                }
                event.consume();
            }
        });

    }


    void supprimerPaiement(String idPdv, String idComm, String date){
        Thread t = new Thread(() -> {
            CloseableHttpClient httpclient = HttpClients.createDefault();

            try {
                HttpUriRequest httppost = RequestBuilder.post()
                        .setUri(new URI("http://localhost/EasyVente/deletePaiement.php"))
                        .addParameter("IdComm", idComm)
                        .addParameter("IdPdv", idPdv)
                        .addParameter("IdUser", User.Id)
                        .addParameter("DatePaiement", date)
                        .build();

                try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                    Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));

                    String statut = (String) ((JSONObject) obj).get("statut");
                    Platform.runLater(() -> {
                        if (statut.equals("success")) {


                        } else {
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

    void ajouterPaiement(String idPdv, String idComm, String date){
        Thread t = new Thread(() -> {
            CloseableHttpClient httpclient = HttpClients.createDefault();

            try {
                HttpUriRequest httppost = RequestBuilder.post()
                        .setUri(new URI("http://localhost/EasyVente/addPaiement.php"))
                        .addParameter("IdComm", idComm)
                        .addParameter("IdPdv", idPdv)
                        .addParameter("IdUser", User.Id)
                        .addParameter("DatePaiement", date)
                        .build();

                try (CloseableHttpResponse response = httpclient.execute(httppost)) {
                    Object obj = new JSONParser().parse(EntityUtils.toString(response.getEntity()));

                    String statut = (String) ((JSONObject) obj).get("statut");
                    Platform.runLater(() -> {
                        if (statut.equals("success")) {


                        } else {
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

    }
}
