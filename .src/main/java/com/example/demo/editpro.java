package com.example.demo;
import com.example.demo.emloyee;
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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class editpro {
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
    private JFXTextField passward;
    @FXML
    private  DatePicker  hire;//entraydate
    @FXML
    private Button saveB;
    @FXML
    private JFXComboBox<String> tybe;


    public void initialize() {
        tybe.setItems(FXCollections.observableArrayList("Office Furniture", "Living Room Furniture", "Kitchen Furniture"));
        tybe.setValue("Select an Option");
        saveB.setDisable(true);
        searchid.setEditable(true);
        searchid.setText("");
        firstname.setText("");
        secondname.setText("");
        therdname.setText("");
        phonenum.setText("");
        salary.setText("");
        passward.setText("");
    }

    @FXML
    private Label fn;
    @FXML
    private Label mn;
    @FXML
    private Label ln;
    @FXML
    private Label pass;
    @FXML
    private Label phon;
    @FXML
    private Label sal;
    @FXML
    private Label adm;
    @FXML
    private Label id;
    @FXML
    private Label updateDone;



    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";

    @FXML
    private prodect mainController;
    @FXML
    public void setmainController(prodect prodect) {
        mainController= prodect;
    }

    @FXML
    public void search(ActionEvent event) {
        updateDone.setVisible(false);
        try {

            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            if(searchid.getText() != "") {
                String sql = "SELECT * FROM public.goods WHERE id = " + searchid.getText();
                ResultSet rs = stmt.executeQuery(sql);

                if (rs.next()) {
                    firstname.setText(rs.getString("name"));
                    secondname.setText(rs.getString("supplirename"));
                    therdname.setText(rs.getString("ware_house"));
                    salary.setText(rs.getString("amount"));
                    hire.setValue(LocalDate.parse(rs.getString("entrydate")));
                    phonenum.setText(rs.getString("sellingprice"));
                    passward.setText(rs.getString("purchaseprice"));
                    tybe.setValue(rs.getString("section"));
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
        phon.setVisible(false);
        adm.setVisible(false);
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

        String  passwarde = passward.getText();
        if(!passwarde.matches("\\d+") && passward.getText() == "")
        {
            f = false;
            pass.setVisible(true);
        }
        String tybee ="";
        if(tybe.getValue() != "Select an Option") {tybee = tybe.getValue();}
        else {
            f = false;
            adm.setVisible(true);
        }
        String  salarye = salary.getText();
        if (!salarye.matches("\\d+(\\.\\d+)?") && salary.getText() == "" ) {
            f =false;
            sal.setVisible(true);
        }
        String  phonenume = phonenum.getText();
        if (!phonenume.matches("\\d+(\\.\\d+)?") && phonenum.getText() == "" ) {
            f =false;
            phon.setVisible(true);
        }


        if(f) {
            try {
                Connection conn = DriverManager.getConnection(url, user, password);
                String hiree="";
                Statement stmt = conn.createStatement();
                LocalDate selectedDate = hire.getValue();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                if(selectedDate != null) {
                    hiree = selectedDate.format(formatter);
                }
                String sql = "UPDATE public.goods SET " +
                        "name = '" + firstnamee + "', " +
                        "supplirename = '" + secondnamee + "', " +
                        "entrydate = '" + hiree + "', " +
                        "amount = '" + salarye + "', " +
                        "ware_house = '" + therdnamee + "', " +
                        "purchaseprice = '" + passwarde + "', " +
                        "section = '" + tybee + "', " +
                        "sellingprice = '" + phonenume + "' " +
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
