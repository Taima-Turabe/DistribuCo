package com.example.demo;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import com.jfoenix.controls.JFXTextField;
import com.jfoenix.controls.JFXComboBox;

import javafx.collections.FXCollections;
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

public class addcus {
    @FXML
    private JFXTextField firstname;
    @FXML
    private JFXTextField secondname;
    @FXML
    private JFXTextField therdname;
    @FXML
    private JFXTextField salary;
    @FXML
    private JFXTextField phonenum;
    @FXML
    private JFXTextField email;
    @FXML
    private JFXTextField passward;
    @FXML
    private Label fn;//
    @FXML
    private Label mn;//
    @FXML
    private Label ln;//
    @FXML
    private Label pass;//
    @FXML
    private Label em;//
    @FXML
    private Label phon;//
    @FXML
    private Label sal;//

    @FXML
    private custamer aa;

    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    public void setFirstController(custamer custamer) {
        aa=custamer;
    }
    public void add(ActionEvent event) {

        fn.setVisible(false);
        mn.setVisible(false);
        ln.setVisible(false);
        pass.setVisible(false);
        sal.setVisible(false);
        em.setVisible(false);
        phon.setVisible(false);


        boolean f =true;
        String firstnamee ="";
        String  secondnamee ="" ;
        String  therdnamee="" ;
        String  emaile ="";
        String  passwarde="";


        if(firstname.getText() != "") {
            firstnamee = firstname.getText();
        }
        else{
            f=false;
            fn.setVisible(true);
        }

        if(secondname.getText() != "") {
            secondnamee = secondname.getText();
        }
        else {
            f = false;
            mn.setVisible(true);
        }
        if(therdname.getText() != "") {
            therdnamee = therdname.getText();
        }
        else {
            f = false;
            ln.setVisible(true);
        }

        if(email.getText() != "") {
            emaile = email.getText();
        }
        else {
            f = false;
            em.setVisible(true);
        }
        if(passward.getText() != "") {
            passwarde = passward.getText();
        }
        else {
            f = false;
            pass.setVisible(true);
        }
        String  salarye = salary.getText();
        if (!salarye.matches("\\d+") && salary.getText() != "" ) {
            f =false;
            sal.setVisible(true);
        }

        String  phonenume = phonenum.getText();
        if (!phonenume.matches("\\d+") && phonenum.getText() != "" ) {
            f =false;
            phon.setVisible(true);
        }




        if(f) {

            String sql = "INSERT INTO public.customer(\n" +
                    "\t firstname, secondname, therdname, phonenum,address_city,address_street, dept)" +
                    " VALUES ('" + firstnamee + "', '" + secondnamee + "', '" + therdnamee + "', '" + phonenume + "', '" + emaile + "', '" + passwarde + "', '" + salarye + "')";

            int generatedId = 0;
            try {
                Connection conn = DriverManager.getConnection(url, user, password);
                Statement stmt = conn.createStatement();
                String fullName = firstnamee + " " + secondnamee + " " + therdnamee;
                try {
                    stmt.executeUpdate(sql, Statement.RETURN_GENERATED_KEYS);
                    ResultSet generatedKeys = stmt.getGeneratedKeys();
                    generatedId = 0;
                    if (generatedKeys.next()) {
                        generatedId = generatedKeys.getInt(1);
                    }


                    custamerr newEmployee = new custamerr(new JFXCheckBox(),generatedId, fullName,Integer.parseInt(phonenume), emaile, passwarde,Double.parseDouble(salarye) ,aa.tabel);
                    aa.paymentList.add(newEmployee);

                    aa.tabel.setItems(aa.paymentList);

                    JOptionPane.showMessageDialog(null, "Record inserted successfully with ID: " + generatedId);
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
