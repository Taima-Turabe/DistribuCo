package com.example.demo;

import com.jfoenix.controls.JFXCheckBox;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import javax.swing.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class addshak {

    @FXML
    private DatePicker shakdate;
    @FXML
    private JFXComboBox<String> bank;

    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    @FXML
    private addpay pay;
    int vid =0;
    public void setSecondController(addpay paymentt ,int vidd) {
        pay=paymentt;
        vid = vidd;
    }
    private editpay payy;
    public void setTherdController(editpay paymentt ,int vidd) {
        payy=paymentt;
        vid = vidd;
    }


    @FXML
    public void initialize() {
        bank.setItems(FXCollections.observableArrayList("Bank of Palestine","Arab Islamic Bank","Al Quds Bank","Safa Bank","Arab Bank","Bank of Jordan","The National Bank TNB"));
    }
    @FXML
    private Label bnk;
    @FXML
    private Label dat;


    public void add(ActionEvent event) {

        bnk.setVisible(false);
        dat.setVisible(false);
        boolean f =true;

        String  shakdatee =null ;
        String  bankk = "Select an Option" ;


        if (shakdate.getValue() != null) {
            LocalDate selectedDate = shakdate.getValue();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            shakdatee = selectedDate.format(formatter);
        }
        else{
            f = false;
            dat.setVisible(true);
        }

        if (bank.getValue() != null && !bank.getValue().equals("Select an Option")) {
            bankk = bank.getValue();
        } else {
            f = false;
            bnk.setVisible(true);
        }

        if(f) {

            String sql = "INSERT INTO public.shkat(\n" +
                    "\t bank, voucherid, date, status)" +
                    " VALUES ('" + bankk + "', '" + vid + "', '" + shakdatee + "', '" + "Not Cashed" + "')";

            int generatedId = 0;
            try {
                Connection conn = DriverManager.getConnection(url, user, password);
                Statement stmt = conn.createStatement();
                try {
                    stmt.executeUpdate(sql, Statement.RETURN_GENERATED_KEYS);
                    ResultSet generatedKeys = stmt.getGeneratedKeys();
                    generatedId = 0;
                    if (generatedKeys.next()) {
                        generatedId = generatedKeys.getInt(1);
                    }




                    JOptionPane.showMessageDialog(null, "Record inserted successfully with ID: " + generatedId);
                }catch (SQLException e) {
                    e.printStackTrace();
                }

            }
                catch (SQLException e) {
                e.printStackTrace();
            }
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.close();

        }

    }

}
