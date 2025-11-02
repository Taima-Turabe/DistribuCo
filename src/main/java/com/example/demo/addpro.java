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

public class addpro {
    @FXML
    private JFXTextField firstname;//name
    @FXML
    private JFXTextField secondname;//suppliername
    @FXML
    private JFXTextField therdname;//werehouse
    @FXML
    private  DatePicker  hire;//entraydate
    @FXML
    private JFXTextField salary;//amount
    @FXML
    private JFXTextField email;//seelingprice
    @FXML
    private JFXTextField passward;//purchprice
    @FXML
    private Label fn;
    @FXML
    private Label mn;
    @FXML
    private Label ln;
    @FXML
    private Label pass;
    @FXML
    private Label em;
    @FXML
    private Label sal;
    @FXML
    private Label adm;
    @FXML
    private JFXComboBox<String> tybe ;//section
    @FXML
    public void initialize() {
        tybe.setItems(FXCollections.observableArrayList("Office Furniture", "Living Room Furniture", "Kitchen Furniture"));
    }


    @FXML
    private prodect aa;

    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    public void setFirstController(prodect emloyee) {
        aa=emloyee;
    }
    public void add(ActionEvent event) {

        fn.setVisible(false);
        mn.setVisible(false);
        ln.setVisible(false);
        pass.setVisible(false);
        sal.setVisible(false);
        em.setVisible(false);
        adm.setVisible(false);


        boolean f =true;
        String firstnamee ="";
        String  secondnamee ="" ;
        String  therdnamee="" ;
        String  emaile ="";
        String tybee ="";
        String hiree =null;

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
        LocalDate selectedDate = hire.getValue();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        if(selectedDate != null) {
            hiree = selectedDate.format(formatter);
        }
        else
            hiree = "";
        emaile = email.getText();
        if(!emaile.matches("\\d+(\\.\\d+)?") && email.getText() == "") {
            f=false;
            em.setVisible(true);
        }
        String passwarde = passward.getText();
        if(!passwarde.matches("\\d+(\\.\\d+)?") && passward.getText() == "") {
            f=false;
            pass.setVisible(true);
        }
        if(tybe.getValue() != "Select an Option") {
            tybee = tybe.getValue();
        }
        else {
            f = false;
            adm.setVisible(true);
        }
        String  salarye = salary.getText();
        if (!salarye.matches("\\d+(\\.\\d+)?") && salary.getText() == "" ) {
            f =false;
            sal.setVisible(true);
        }

        if(f) {

            String sql = "INSERT INTO public.goods(\n" +
                    "\t name, supplirename,entrydate,amount,ware_house,purchaseprice,sellingprice,section)" +
                    " VALUES ('" + firstnamee + "', '" + secondnamee+ "', '" +hiree + "', '" + salarye + "', '" + therdnamee + "', '" + passwarde + "', '" + emaile + "', '" + tybee + "')";

            int generatedId = 0;
            try {
                Connection conn = DriverManager.getConnection(url, user, password);
                Statement stmt = conn.createStatement();
                    stmt.executeUpdate(sql, Statement.RETURN_GENERATED_KEYS);
                    ResultSet generatedKeys = stmt.getGeneratedKeys();
                    generatedId = 0;
                    if (generatedKeys.next()) {
                        generatedId = generatedKeys.getInt(1);
                    }


                    prodectt newEmployee = new prodectt(new JFXCheckBox(),generatedId, firstnamee, secondnamee, hiree,Integer.parseInt(salarye), therdnamee,Double.parseDouble( passwarde), Double.parseDouble(emaile), tybee,aa.tabel);
                    aa.paymentList.add(newEmployee);

                    aa.tabel.setItems(aa.paymentList);


                    Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
                    stage.close();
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
