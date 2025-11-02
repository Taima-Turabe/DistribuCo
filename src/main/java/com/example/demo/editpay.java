package com.example.demo;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class editpay {
    @FXML
    private JFXTextField searchid;
    @FXML
    private JFXTextField amount;
    @FXML
    private Button saveB;
    @FXML
    private JFXComboBox<String> cid;
    @FXML
    private DatePicker paydate;
    @FXML
    private JFXComboBox<String> payM;

    public void initialize() {
        ObservableList<String> customerIDs = FXCollections.observableArrayList();
        ObservableList<String> EmployeeIDs = FXCollections.observableArrayList();


        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            Statement stmt = conn.createStatement();
            String sql = "SELECT id FROM public.customer"; // استعلام لجلب جميع الـ ID من جدول customer
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                customerIDs.add(String.valueOf(rs.getInt("id")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        cid.setItems(customerIDs);

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            Statement stmt = conn.createStatement();
            String sql = "SELECT id FROM public.employee"; // استعلام لجلب جميع الـ ID من جدول customer
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                EmployeeIDs.add(String.valueOf(rs.getInt("id")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        payM.setItems(FXCollections.observableArrayList("shak","kash"));

        saveB.setDisable(true);
        searchid.setEditable(true);
        searchid.setText("");
        amount.setText("");
        cid.setValue("");
    }



    @FXML
    private Label am;
    @FXML
    private Label updateDone;
    @FXML
    private Label id;




    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";

    @FXML
    private payment mainController;
    @FXML
    public void setmainController(payment pay) {
        mainController= pay;
    }
    String oldPayM;
    String vidd;

    @FXML
    public void search(ActionEvent event) {

        updateDone.setVisible(false);
        try {

            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            if(searchid.getText() != "") {
                vidd = searchid.getText();
                System.out.println(vidd);
                String sql = "SELECT * FROM public.receiptvoucher WHERE id = " + searchid.getText();
                ResultSet rs = stmt.executeQuery(sql);

                if (rs.next()) {
                    amount.setText(rs.getString("amount"));
                    cid.setValue(rs.getString("customerid"));
                    payM.setValue(rs.getString("vouchermethos"));
                    oldPayM = payM.getValue();
                    String dateString = rs.getString("date");
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    LocalDate date = LocalDate.parse(dateString, formatter);
                    paydate.setValue(date);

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

        am.setVisible(false);
        boolean f =true;

        String paydatee = "";
        LocalDate selectedDate = paydate.getValue();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        paydatee = selectedDate.format(formatter);

        String cidd = cid.getValue();
        String payMm = payM.getValue();

        String  amounte = amount.getText();
        if (!amounte.matches("\\d+") && amount.getText() != "" ) {
            f =false;
            am.setVisible(true);
        }


        if(f) {
            try {
                Connection conn = DriverManager.getConnection(url, user, password);
                Statement stmt = conn.createStatement();

                String sql = "UPDATE public.receiptvoucher SET " +
                        "customerid = '" + cidd + "', " +
                        "vouchermethos = '" + payMm +"' ,"+
                        "amount = '" + amounte + "', " +
                        "date = '" + paydatee + "' " +
                        "WHERE id = " + searchid.getText();

                stmt.executeUpdate(sql);

                // Update the TableView in the main interface
                mainController.refreshTable();


            } catch (SQLException e) {
                e.printStackTrace();
            }

            initialize();
            updateDone.setVisible(true);
            if (payMm.equals("shak") && oldPayM.equals("kash")) {
                try {
                    addShak(Integer.parseInt(vidd));

                }
                catch (IOException e){
                    e.printStackTrace();
                }

            }
            else if(payMm.equals("kash") && oldPayM.equals("shak")) {
                String searchIdText = vidd;
                if (!searchIdText.isEmpty()) {
                    try {
                        String sql = "DELETE FROM shkat WHERE voucherid = ?";
                        Connection conn = DriverManager.getConnection(url, user, password);
                        PreparedStatement pstmt = conn.prepareStatement(sql);
                        pstmt.setInt(1, Integer.parseInt(searchIdText)); // Set the voucher ID as a parameter
                        pstmt.executeUpdate();
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    System.out.println("Voucher ID is empty or invalid.");
                    // Optionally show an error message to the user
                }

            }
        }
    }

    @FXML
    public void cancel(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
    public void addShak(int pid) throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("addshak.fxml"));
            Parent root = loader.load();
            com.example.demo.addshak serch = loader.getController();
            serch.setTherdController(this,pid);
            Stage stage = new Stage();
            stage.initStyle(StageStyle.UNDECORATED);
            stage.setX(565);
            stage.setY(150);
            stage.setScene(new Scene(root));
            stage.show();


        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
