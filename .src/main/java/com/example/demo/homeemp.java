package com.example.demo;
import javafx.event.ActionEvent;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.fxml.Initializable;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class homeemp implements Initializable {
    @FXML
    private BarChart<String, Double> chat;
    com.example.demo.logg l = new com.example.demo.logg();
    @FXML
    private PieChart pp;
    @FXML
    Label name  ;
    @FXML
    Label order;
    @FXML
    Label custamer;
    @FXML
    Label profet;
    @FXML
    Label shakat;
    int countorder;
    int countcutamer;



    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";


    @FXML
    public void initialize(URL location, ResourceBundle resources) {

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            String sql = "select COUNT(*) from public.order where id =" +UserSession.getSignInId();
            ResultSet rs = stmt.executeQuery(sql);
            if(rs.next()) {
                countorder = rs.getInt(1);
            }
            String sql1 = "select COUNT(*) from public.customer ";
            ResultSet rs1 = stmt.executeQuery(sql1);
            if(rs1.next()) {
                countcutamer = rs1.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        order.setText(""+countorder);
        custamer.setText("" + countcutamer);




    }

    public void setUsername(String username) {
        // Set the text of the welcomeLabel to "Hello, username"
        name.setText("Welcome back, "+ username+"! Ready to make today productive?");
    }




    public void emloyee (ActionEvent event){
        try {
            Parent secondRoot = FXMLLoader.load(getClass().getResource("employy.fxml"));
            Scene newScene = new Scene(secondRoot);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(newScene);
        }
        catch (IOException e) {
            e.printStackTrace();

        }
    }

    public void home(ActionEvent event) throws IOException {
        menu(event,"homeemp.fxml");

    }
    public void prodect(ActionEvent event) throws IOException {
        menu(event,"prodectemp.fxml");

    }
    public void paymnt(ActionEvent event) throws IOException {

          menu(event,"paymentemp.fxml");
    }
    public void order(ActionEvent event) throws IOException {
         menu(event,"orderemp.fxml");

    }
    public void shak(ActionEvent event) throws IOException {
             menu(event,"shakemp.fxml");
    }
    public void custamers(ActionEvent event) throws IOException {
        menu(event,"custameremp.fxml");
    }
    public void logout(ActionEvent event) throws IOException {

        menu(event,"Tlogin.fxml");

    }

    public void menu(ActionEvent event,String cc) throws IOException {
        try {
            Parent secondRoot = FXMLLoader.load(getClass().getResource(cc));
            Scene newScene = new Scene(secondRoot);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(newScene);
        }
        catch (IOException e) {
            e.printStackTrace();

        }
    }

}



