package com.example.demo;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
//import javafx.scene.media.AudioClip;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.fxml.Initializable;
//import org.controlsfx.control.Notifications;
import javafx.scene.image.Image;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class home implements Initializable {
    @FXML
    private BarChart<String, Integer> chat;
    com.example.demo.logg l = new com.example.demo.logg();
    @FXML
    private PieChart pp;
    @FXML
    Label name;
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
    double countprofet=0 ;
    int countshakat;
    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";

    @FXML
    public void initialize(URL location, ResourceBundle resources) {
            //String soundPath = getClass().getResource("/login.image/mixkit-correct-answer-tone-2870.wav").toString();
            //AudioClip notificationSound = new AudioClip(soundPath);
          //  notificationSound.play();
           // InputStream imageStream = getClass().getResourceAsStream("/login.image/true.png");
          //  Image image = new Image(imageStream);
          //  Notifications notifications = Notifications.create();
          //  notifications.graphic(new ImageView(image));
//            notifications.text("Login Successful \n \n ");
          //  notifications.hideAfter(Duration.seconds(10));
          //  notifications.position(Pos.BASELINE_RIGHT);
          //  notifications.show();




        chat.setCategoryGap(50); // الفجوة بين الفئات
        chat.setBarGap(5); // الفجوة بين الأعمدة
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            String sql = "select COUNT(*) from public.order";
            ResultSet rs = stmt.executeQuery(sql);
            if(rs.next()) {
                 countorder = rs.getInt(1);
                 order.setText(String.valueOf(countorder));
            }
            String sql1 = "select COUNT(*) from public.customer";
            ResultSet rs1 = stmt.executeQuery(sql1);
            if(rs1.next()) {
                countcutamer = rs1.getInt(1);
                custamer.setText(String.valueOf(countcutamer));
            }
            String sql2 = "select profit from public.order";
            ResultSet rs2 = stmt.executeQuery(sql2);
            while (rs2.next()) {
                countprofet += rs2.getDouble("profit");
                profet.setText(String.valueOf(countprofet));
            }
            String sql3 = "select COUNT(*) from public.shkat";
            ResultSet rs3 = stmt.executeQuery(sql3);
            if(rs3.next()) {
                countshakat = rs3.getInt(1);
                shakat.setText(String.valueOf(countshakat));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        Connection conn = null;
        try {
            Connection conn1 = DriverManager.getConnection(url, user, password);
            String sql = "SELECT COUNT(*) FROM \"order\" WHERE DATE(date) = CURRENT_DATE - INTERVAL '4 day'";
            String sql1 = "SELECT COUNT(*) FROM \"order\" WHERE DATE(date) = CURRENT_DATE - INTERVAL '3 day'";
            String sql2 = "SELECT COUNT(*) FROM \"order\" WHERE DATE(date) = CURRENT_DATE - INTERVAL '2 day'";
            String sql3 = "SELECT COUNT(*) FROM \"order\" WHERE DATE(date) = CURRENT_DATE - INTERVAL '1 day'";
            String sql4 = "SELECT COUNT(*) FROM \"order\" WHERE DATE(date) = CURRENT_DATE";
            String day ="SELECT TO_CHAR(CURRENT_DATE , 'YYYY-MM-DD') AS yesterday_date;\n";
            String day1 ="SELECT TO_CHAR(CURRENT_DATE - INTERVAL '1 day', 'YYYY-MM-DD') AS yesterday_date;\n";
            String day2 ="SELECT TO_CHAR(CURRENT_DATE - INTERVAL '2 day', 'YYYY-MM-DD') AS yesterday_date;\n";
            String day3 ="SELECT TO_CHAR(CURRENT_DATE - INTERVAL '3 day', 'YYYY-MM-DD') AS yesterday_date;\n";
            String day4 ="SELECT TO_CHAR(CURRENT_DATE - INTERVAL '3 day', 'YYYY-MM-DD') AS yesterday_date;\n";
            Statement stmt9 = conn1.createStatement();
            ResultSet rs9 = stmt9.executeQuery(day4);
            Statement stmt10 = conn1.createStatement();
            ResultSet r10 = stmt10.executeQuery(day3);
            Statement stmt6 = conn1.createStatement();
            ResultSet rs6 = stmt6.executeQuery(day);
            Statement stmt7 = conn1.createStatement();
            ResultSet rs7 = stmt7.executeQuery(day1);
            Statement stmt8 = conn1.createStatement();
            ResultSet rs8 = stmt8.executeQuery(day2);

            Statement stmt1 = conn1.createStatement();
            ResultSet rs5 = stmt1.executeQuery(sql);
            Statement stmt2 = conn1.createStatement();
            ResultSet rs1 = stmt2.executeQuery(sql1);
            Statement stmt3 = conn1.createStatement();
            ResultSet rs2 = stmt3.executeQuery(sql2);
            Statement stmt4 = conn1.createStatement();
            ResultSet rs3 = stmt4.executeQuery(sql3);
            Statement stmt5 = conn1.createStatement();
            ResultSet rs4 = stmt5.executeQuery(sql4);

            XYChart.Series<String, Integer> ab = new XYChart.Series<>();

            if (rs5.next()) {
                if (r10.next()) {
                    ab.getData().add(new XYChart.Data<>(r10.getString(1), rs5.getInt(1)));
                }
            }

            if (rs1.next()) {
                if(rs9.next()) {
                    ab.getData().add(new XYChart.Data<>(rs9.getString(1), rs1.getInt(1)));
                }
            }

            if (rs2.next()) {
                if(rs8.next()) {}
                ab.getData().add(new XYChart.Data<>(rs8.getString(1), rs2.getInt(1)));
            }

            if (rs3.next()) {
                if(rs7.next()) {
                    ab.getData().add(new XYChart.Data<>(rs7.getString(1), rs3.getInt(1)));
                }
            }

            if (rs4.next()) {
                if(rs6.next()) {}
                ab.getData().add(new XYChart.Data<>(rs6.getString(1),rs4.getInt(1) ));
            }


            rs5.close();
            rs1.close();
            rs2.close();
            rs3.close();
            rs4.close();
            ab.setName("Order");
            chat.getData().addAll(ab);
            applyScaleTransition(ab);


            String aa="SELECT COUNT(*) FROM \"goods\" WHERE section = 'Office Furniture'";
            String aab="SELECT COUNT(*) FROM \"goods\" WHERE section = 'Living Room Furniture'";
            String aac="SELECT COUNT(*) FROM \"goods\" WHERE section = 'Kitchen Furniture'";
            Statement stmt88 = conn1.createStatement();
            ResultSet rs88 = stmt88.executeQuery(aa);
            Statement stmt99= conn1.createStatement();
            ResultSet rs99 = stmt99.executeQuery(aab);
            Statement stmt77 = conn1.createStatement();
            ResultSet rs77 = stmt77.executeQuery(aac);
            if(rs88.next()) {
                PieChart.Data slice1 = new PieChart.Data("Office", rs88.getInt(1));
                pp.getData().add(slice1);
            }
            if(rs99.next()) {
                PieChart.Data slice2 = new PieChart.Data("Living_Room", rs99.getInt(1));
                pp.getData().add(slice2);
            }
            if(rs77.next()) {
                PieChart.Data slice3 = new PieChart.Data("Kitchen", rs77.getInt(1));
                pp.getData().add(slice3);
            }

            applyScaleTransitio(pp);
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }

    }
    private void applyScaleTransition(XYChart.Series<String, Integer> series) {

        SequentialTransition sequentialTransition = new SequentialTransition();

        for (XYChart.Data<String, Integer> data : series.getData()) {
            Node node = data.getNode();
            if (node != null) {
                node.setScaleY(0);

                ScaleTransition scaleTransition = new ScaleTransition(Duration.seconds(0.3), node);
                scaleTransition.setToY(1);

                sequentialTransition.getChildren().add(scaleTransition);
            }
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

    public void setUsername(String username) {
        name.setText("Hello, " + username);
    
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
        menu(event,"home.fxml");

    }
    public void employy(ActionEvent event) throws IOException {
        menu(event,"employy.fxml");

    }
    public void prodect(ActionEvent event) throws IOException {
         menu(event,"prodect.fxml");

    }
    public void paymnt(ActionEvent event) throws IOException {
            menu(event,"payment.fxml");
    }
    public void order(ActionEvent event) throws IOException {

    menu(event,"order.fxml");
    }
    public void cars(ActionEvent event) throws IOException {
        menu(event,"car.fxml");

    }
    public void shak(ActionEvent event) throws IOException {
      menu(event,"shak.fxml");
    }
    public void custamers(ActionEvent event) throws IOException {
        menu(event,"custamer.fxml");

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



