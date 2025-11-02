package com.example.demo;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
//import org.controlsfx.control.Notifications;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class HelloController implements Initializable {
    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    @FXML
    private BarChart<String, Double> chat;

    @FXML
    private PieChart pp;



    @FXML
    protected void onHelloButtonClick(ActionEvent event) throws IOException{
        try {
            Parent secondRoot = FXMLLoader.load(getClass().getResource("payment.fxml"));
            Scene newScene = new Scene(secondRoot);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(newScene);
        }
        catch (IOException e) {
            e.printStackTrace();

        }

      try (Connection conn = DriverManager.getConnection(url, user, password)) {
       } catch (SQLException e) {
            System.err.println("SQL Exception: " + e.getMessage());
      }

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        chat.setCategoryGap(50); // الفجوة بين الفئات
        chat.setBarGap(5); // الفجوة بين الأعمدة

        XYChart.Series<String, Double> ab = new XYChart.Series<>();
        XYChart.Series<String, Double> cc = new XYChart.Series<>();
        ab.getData().add(new XYChart.Data<>("ayham", 50.5));
        ab.getData().add(new XYChart.Data<>("Taima", 40.5));
        cc.getData().add(new XYChart.Data<>("Hassan", 30.5));
        cc.getData().add(new XYChart.Data<>("obada", 20.5));
        cc.getData().add(new XYChart.Data<>("rana", 25.5));
        ab.setName("Company");
        cc.setName("ayham");
        chat.getData().addAll(ab, cc);
        applyScaleTransition(ab);
        applyScaleTransition(cc);

        PieChart.Data slice1 = new PieChart.Data("hassan", 30);
        PieChart.Data slice2 = new PieChart.Data("Category 2", 25);
        PieChart.Data slice3 = new PieChart.Data("Category 3", 45);


        pp.getData().addAll(slice1, slice2, slice3);
        applyScaleTransitio(pp);




    }
    private void applyScaleTransition(XYChart.Series<String, Double> series) {
        SequentialTransition sequentialTransition = new SequentialTransition();

        for (XYChart.Data<String, Double> data : series.getData()) {
            Node node = data.getNode();
            node.setScaleY(0);

            ScaleTransition scaleTransition = new ScaleTransition(Duration.seconds(0.8), node);
            scaleTransition.setToY(1);

            sequentialTransition.getChildren().add(scaleTransition);
        }

        sequentialTransition.play();
    }

    private void applyScaleTransitio(PieChart pieChart) {
        SequentialTransition sequentialTransition = new SequentialTransition();

        for (PieChart.Data data : pieChart.getData()) {
            Node node = data.getNode();
            node.setScaleY(0);

            ScaleTransition scaleTransition = new ScaleTransition(Duration.seconds(0.5), node);
            scaleTransition.setToY(1);

            sequentialTransition.getChildren().add(scaleTransition);
        }

        sequentialTransition.play();
    }
}
