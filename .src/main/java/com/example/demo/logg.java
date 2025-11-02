package com.example.demo;

import com.example.demo.home;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import java.net.URL;
import java.sql.Connection;
import java.util.ArrayList;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;

import javafx.scene.control.*;


import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import javax.print.DocFlavor;
import java.io.IOException;
import java.util.ResourceBundle;


public class logg  {
    ArrayList arrayList= new ArrayList();
    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";

    @FXML
    public TextField username=null;

    @FXML
    public PasswordField pass=null;
    public TextField passVis = null;
    public Label err =null;
    @FXML
    public Button invisbB = null ;
    @FXML
    public Button visbB = null;
    boolean v = false;
    String namee ;
    int pa=0;
    static int idd;
    Connection conn;
    Statement stmt;
    ResultSet rs;


    @FXML
    protected void onHelloButtonClick(ActionEvent event) throws IOException, SQLException {
        if(v == true)
            pass.setText(passVis.getText());

        try {
            conn = DriverManager.getConnection(url, user, password);
            stmt = conn.createStatement();
            String sql = "select id,email,passward,tybe,first_name from public.employee";

            rs = stmt.executeQuery(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        while (rs.next()) {

            if (rs.getString("email").equals(username.getText())) {
                pa=1;
                if (rs.getString("passward").equals(pass.getText()) ) {
                    try {
                        if(rs.getString("tybe").equals("admin")) {
                            UserSession.setSignInId(rs.getInt("id"));
                            myclass.namer="admin";
                            FXMLLoader loader = new FXMLLoader(getClass().getResource("home.fxml"));
                            Parent secondRoot = loader.load();
                            home homeController = loader.getController();
                            homeController.setUsername(rs.getString("first_name"));
                            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
                            window.setScene(new Scene(secondRoot));
                            window.centerOnScreen();


                        }
                        else{
                            UserSession.setSignInId(rs.getInt("id"));
                            FXMLLoader loader = new FXMLLoader(getClass().getResource("homeemp.fxml"));
                            UserSession.setSignInId(rs.getInt("id"));
                            Parent secondRoot = loader.load();
                            homeemp homeController = loader.getController();
                            homeController.setUsername(rs.getString("first_name"));
                            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
                            window.setScene(new Scene(secondRoot));
                            window.centerOnScreen();
                        }
                    }
                    catch (IOException e) {
                        e.printStackTrace();

                    }

                }
                else{
                    err.setVisible(true);
                    err.setText("Invalid password !");

                }
            }
        }
        if (pa == 0) {
            err.setVisible(true);
            err.setText("Invalid email !");
        }
        rs.close();  // Close the ResultSet
        stmt.close();  // Close the Statement
        conn.close();  // Close the Connection

    }





    @FXML
    protected void onHelloEyeClick (ActionEvent event) throws IOException {
        v = !v;
        
        if(v == true){

            visbB.setVisible(false);
            invisbB.setVisible(true);

            pass.setVisible(false);
            passVis.setVisible(true);
            passVis.setText(pass.getText());

        }
        else{
            invisbB.setVisible(false);
            visbB.setVisible(true);

            passVis.setVisible(false);
            pass.setVisible(true);
            pass.setText(passVis.getText());


        }

    }
    public class myclass {
        public static String namer = "";
    }
    String getName (){
        return namee;
    }



}