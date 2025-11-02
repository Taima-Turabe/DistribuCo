module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.jfoenix;
   // requires org.controlsfx.controls;
    requires java.sql;
    requires java.desktop;
    requires jdk.jfr;
   // requires java.mail;
    requires java.xml.crypto;
   // requires javafx.media;
    // requires javafx.media;


    opens com.example.demo to javafx.fxml;
    exports com.example.demo;
}