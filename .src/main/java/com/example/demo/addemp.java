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

public class addemp {
    @FXML
    private JFXTextField firstname;
    @FXML
    private JFXTextField secondname;
    @FXML
    private JFXTextField therdname;
    @FXML
    private  DatePicker  hire;

    @FXML
    private JFXTextField salary;
    @FXML
    private JFXTextField phonenum;
    @FXML
    private JFXTextField email;
    @FXML
    private JFXTextField passward;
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
    private Label phon;
    @FXML
    private Label sal;
    @FXML
    private Label adm;
    @FXML
    private JFXComboBox<String> tybe ;
    @FXML
    public void initialize() {
        tybe.setItems(FXCollections.observableArrayList("admin", "not admin"));
    }


    @FXML
    private emloyee aa;

    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    public void setFirstController(emloyee emloyee) {
        aa=emloyee;
    }
    public void add(ActionEvent event) {

        fn.setVisible(false);
        mn.setVisible(false);
        ln.setVisible(false);
        pass.setVisible(false);
        sal.setVisible(false);
        em.setVisible(false);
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
        if(tybe.getValue() != "Select an Option") {
            tybee = tybe.getValue();
        }
        else {
            f = false;
            adm.setVisible(true);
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

            String sql = "INSERT INTO public.employee(\n" +
                    "\t first_name, second_name, therd_name, hire_date, salary, phonenum, email, passward, tybe)" +
                    " VALUES ('" + firstnamee + "', '" + secondnamee + "', '" + therdnamee + "', '" + hiree + "', '" + salarye + "', '" + phonenume + "', '" + emaile + "', '" + passwarde + "', '" + tybee + "')";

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


                    emplyeee newEmployee = new emplyeee(new JFXCheckBox(),generatedId, fullName, hiree, Integer.parseInt(salarye), Integer.parseInt(phonenume), emaile, passwarde, tybee,aa.tabel);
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
