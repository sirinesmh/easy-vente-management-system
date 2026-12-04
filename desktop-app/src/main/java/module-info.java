module com.example.evodzprojet {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;
    requires com.jfoenix;
    requires java.logging;
    requires httpcore;
    requires httpclient;
    requires httpmime;
    requires json.simple;
    requires com.fasterxml.jackson.databind;
    requires org.controlsfx.controls;
    requires java.desktop;



    opens com.example.evodzprojet to javafx.fxml, javafx.base, javafx.graphics, javafx.controls, java.desktop;
    opens com.example.evodzprojet.Controllers to javafx.fxml, javafx.base, javafx.graphics, javafx.controls, java.desktop;
    opens com.example.evodzprojet.Items to javafx.fxml, javafx.base, javafx.graphics, javafx.controls, java.desktop;
    //opens com.example.evodzprojet.Main to javafx.fxml, javafx.base, javafx.graphics, javafx.controls;
    //opens com.example.evodzprojet.Session to javafx.fxml, javafx.base, javafx.graphics, javafx.controls;
   // opens com.example.evodzprojet.Views to javafx.fxml, javafx.base, javafx.graphics, javafx.controls;




    exports com.example.evodzprojet;
    exports com.example.evodzprojet.Controllers;
    exports com.example.evodzprojet.Items;


}