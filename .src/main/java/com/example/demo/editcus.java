package com.example.demo;
import com.example.demo.custamer;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import javax.swing.*;
import java.sql.*;

public class editcus {
    @FXML
    private JFXTextField searchid;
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
    private Button saveB;


    public void initialize() {
        saveB.setDisable(true);
        searchid.setEditable(true);
        searchid.setText("");
        firstname.setText("");
        secondname.setText("");
        therdname.setText("");
        phonenum.setText("");
        salary.setText("");
        passward.setText("");
        email.setText("");
    }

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
    private Label id;//
    @FXML
    private Label updateDone;



    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";

    @FXML
    private custamer mainController;
    @FXML
    public void setmainController(custamer custamer) {
        mainController= custamer;
    }

    @FXML
    public void search(ActionEvent event) {
        updateDone.setVisible(false);
        try {

            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            if(searchid.getText() != "") {
                String sql = "SELECT * FROM public.customer WHERE id = " + searchid.getText();
                ResultSet rs = stmt.executeQuery(sql);

                if (rs.next()) {
                    firstname.setText(rs.getString("firstname"));
                    secondname.setText(rs.getString("secondname"));
                    therdname.setText(rs.getString("therdname"));
                    salary.setText(rs.getString("dept"));
                    phonenum.setText(rs.getString("phonenum"));
                    email.setText(rs.getString("address_city"));
                    passward.setText(rs.getString("address_street"));
                    saveB.setDisable(false);
                    id.setVisible(false);
                    searchid.setEditable(false);
                } else {
                    id.setVisible(true);
                    searchid.setText("");
                    searchid.setEditable(true);

                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void saveEdit(ActionEvent event) {

        fn.setVisible(false);
        mn.setVisible(false);
        ln.setVisible(false);
        pass.setVisible(false);
        sal.setVisible(false);
        em.setVisible(false);
        phon.setVisible(false);
        boolean f =true;

        String firstnamee ="";
        if(firstname.getText() != "") {firstnamee = firstname.getText();}
        else{
            f=false;
            fn.setVisible(true);
        }
        String  secondnamee ="" ;
        if(secondname.getText() != "") {secondnamee = secondname.getText();}
        else {
            f = false;
            mn.setVisible(true);
        }
        String  therdnamee="" ;
        if(therdname.getText() != "") {therdnamee = therdname.getText();}
        else {
            f = false;
            ln.setVisible(true);
        }
        String  emaile ="";
        if(email.getText() != "") {emaile = email.getText();}
        else {
            f = false;
            em.setVisible(true);
        }
        String  passwarde="";
        if(passward.getText() != "") {passwarde = passward.getText();}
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
            try {
                Connection conn = DriverManager.getConnection(url, user, password);
                Statement stmt = conn.createStatement();

                String sql = "UPDATE public.customer SET " +
                        "firstname = '" + firstnamee + "', " +
                        "secondname = '" + secondnamee + "', " +
                        "therdname = '" + therdnamee + "', " +
                        "phonenum = '" + phonenume + "', " +
                        "address_city = '" + emaile + "', " +
                        "address_street = '" + passwarde + "', " +
                        "dept = '" + salarye + "' " +
                        "WHERE id = " + searchid.getText();

                stmt.executeUpdate(sql);

                // Update the TableView in the main interface
                mainController.refreshTable();


            } catch (SQLException e) {
                e.printStackTrace();
            }

            initialize();
            updateDone.setVisible(true);
        }
    }

    @FXML
    public void cancel(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }


}
