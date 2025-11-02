package com.example.demo;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import com.jfoenix.controls.JFXTextField;
import com.jfoenix.controls.JFXComboBox;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.DatePicker;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.*;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

    public class addcar{
        @FXML
        private JFXTextField phonenum;//numcar
        @FXML
        private JFXTextField secondname;//model
        @FXML
        private JFXTextField salary;//licese
        @FXML
        private DatePicker hire;//lices date
        @FXML
        private JFXComboBox<String> tybe;//idemp
        @FXML
        private Label mn;//model
        @FXML
        private Label phon;//carnum
        @FXML
        private Label sal;//lic
        @FXML
        private Label adm;//idemp


        String url = "jdbc:postgresql://localhost:5432/ayham";
        String user = "postgres";
        String password = "123456";
        @FXML
        public void initialize() throws SQLException {
            ObservableList<String> items = FXCollections.observableArrayList();
            Connection conn = DriverManager.getConnection(url, user, password);
            String sqll="select id from employee";
            Statement stmt2 = conn.createStatement();
            ResultSet rss = stmt2.executeQuery(sqll);
            while(rss.next()){
               items.add(rss.getString("id"));
            }
            tybe.setItems(items);
        }


        @FXML
        private car aa;

        public void setFirstController(car carr) {
            aa=carr;
        }
        public void add(ActionEvent event) {


            mn.setVisible(false);
            sal.setVisible(false);
            phon.setVisible(false);
            adm.setVisible(false);


            boolean f =true;
            String firstnamee ="";
            String  secondnamee ="" ;
            String  therdnamee="" ;
            String  emaile ="";
            String  passwarde="";
            String tybee ="";
            String hiree =null;

            if(secondname.getText() != "") {
                secondnamee = secondname.getText();
            }
            else {
                f = false;
                mn.setVisible(true);
            }

            LocalDate selectedDate = hire.getValue();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            if(selectedDate != null) {
                hiree = selectedDate.format(formatter);
            }
            else
                hiree = "";



            if(tybe.getValue() != "Select an Option") {
                tybee = tybe.getValue();
            }
            else {
                f = false;
                adm.setVisible(true);
            }
            String  salarye = salary.getText();
            if (!salarye.matches("\\d+") && salary.getText() == "" ) {
                f =false;
                sal.setVisible(true);
            }

            String  phonenume = phonenum.getText();
            if (!phonenume.matches("\\d+") && phonenum.getText() == "" ) {
                f =false;
                phon.setVisible(true);
            }




            if(f) {

                String sql = "INSERT INTO public.cars (num_car, model, license, license_date, id_empoyee) " +
                        "VALUES ('" + phonenume + "', '" + secondnamee + "', '" + salarye + "', '" + hiree + "', " + tybee + ")";



                try {
                    Connection conn = DriverManager.getConnection(url, user, password);
                    Statement stmt = conn.createStatement();
                    try {
                        stmt.executeUpdate(sql);
                        String sqll = "select first_name,second_name,therd_name from public.employee where id=" +  Integer.parseInt(tybee);
                        ResultSet rss = stmt.executeQuery(sqll);
                        if (rss.next()) {
                            String name = rss.getString("first_name") + " " + rss.getString("second_name") + " " + rss.getString("therd_name");
                            carr newEmployee = new carr(new JFXCheckBox(), Integer.parseInt(phonenume), secondnamee, Integer.parseInt(salarye), hiree, name, Integer.parseInt(tybee), aa.tabel);
                            aa.carList.add(newEmployee);
                        }
                        aa.tabel.setItems(aa.carList);

                        JOptionPane.showMessageDialog(null, "Record inserted successfully with ID: " );
                        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
                        stage.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }


                } catch (SQLException e) {
                    e.printStackTrace();
                }

            }


        }
        public void cancel(ActionEvent event) {
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.close();
        }
    }


