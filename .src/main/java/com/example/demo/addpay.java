package com.example.demo;
import javafx.collections.ObservableList;

import com.jfoenix.controls.JFXCheckBox;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import javax.swing.*;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class addpay {
    logg l;
    @FXML
    private JFXTextField amount;
    @FXML
    private DatePicker paydate;
    @FXML
    private JFXComboBox<String> paymethod;
    @FXML
    private JFXComboBox<String> cid;

    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    @FXML
    private payment pp;
    public void setFirstController(payment paymentt) {
        pp=paymentt;
    }

    @FXML
    public void initialize() {
        ObservableList<String> customerIDs = FXCollections.observableArrayList();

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

        paymethod.setItems(FXCollections.observableArrayList("shak","kash"));
    }
    @FXML
    private Label am;
    @FXML
    private Label paym;
    @FXML
    private Label ci;
    @FXML
    private Label date;


    public void add(ActionEvent event) throws SQLException {

        am.setVisible(false);
        paym.setVisible(false);
        ci.setVisible(false);
        date.setVisible(false);

        boolean f = true;

        String paydatee = null;
        String paymethodd = "Select an Option";
        String cidd = "Select an Option";
        String amountt = amount.getText();
        if (!amountt.matches("\\d+") || amount.getText() == null) {
            f = false;
            am.setVisible(true);
        }

        if (paydate.getValue() != null) {
            LocalDate selectedDate = paydate.getValue();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            paydatee = selectedDate.format(formatter);
        } else {
            f = false;
            date.setVisible(true);
        }

        if (paymethod.getValue() != null && !paymethod.getValue().equals("Select an Option")) {
            paymethodd = paymethod.getValue();
        } else {
            f = false;
            paym.setVisible(true);
        }
        if (cid.getValue() != null && !cid.getValue().equals("Select an Option")) {
            cidd = cid.getValue();
        } else {
            f = false;
            ci.setVisible(true);
        }


        if (f) {


            try {
                int generatedId = 0;
                String namecus = "";
                String nameemp = "";
                Connection conn = DriverManager.getConnection(url, user, password);
                Statement stmt = conn.createStatement();
                System.out.print("regfeegge");
                String sql = "INSERT INTO public.receiptvoucher(\n" +
                        "\t amount, vouchermethos, date, customerid, employeeid)" +
                        " VALUES ('" + amountt + "', '" + paymethodd + "', '" + paydatee + "', '" + cidd + "', '" + UserSession.getSignInId() + "')";
                stmt.executeUpdate(sql, Statement.RETURN_GENERATED_KEYS);
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                Statement stmt4 = conn.createStatement();
                String sql4 = "UPDATE public.customer SET dept = dept - ? WHERE id = ?";
                  PreparedStatement pstmt4 = conn.prepareStatement(sql4);
                    pstmt4.setInt(1, Integer.parseInt(amountt));
                    pstmt4.setInt(2, Integer.parseInt(cidd));
                     pstmt4.executeUpdate();

                if (generatedKeys.next()) {
                    generatedId = generatedKeys.getInt(1);
                }
                Statement stmt1 = conn.createStatement();
                String sql1 = "select firstname, secondname, therdname from public.customer where id =" + cidd;
                ResultSet rs1 = stmt.executeQuery(sql1);
                if (rs1.next()) {
                    namecus = rs1.getString("firstname") + " " + rs1.getString("secondname") + " " + rs1.getString("therdname");
                }
                Statement stmt2 = conn.createStatement();
                String sql2 = "select first_name, second_name, therd_name from public.employee where id =" + UserSession.getSignInId();
                ResultSet rs2 = stmt.executeQuery(sql2);
                if (rs2.next()) {
                    nameemp = rs2.getString("first_name") + " " + rs2.getString("second_name") + " " + rs2.getString("therd_name");
                }
                paymentlist newpayment = new paymentlist(
                        new JFXCheckBox(), generatedId, Integer.parseInt(amountt), paymethodd, paydatee, namecus, nameemp, Integer.parseInt(cidd), UserSession.getSignInId(), pp.tabel
                );
                pp.paymentListt.add(newpayment);
                pp.tabel.setItems(pp.paymentListt);
                pp.tabel.refresh();

                if (paymethodd.equals("shak")) {
                    addShak(generatedId);
                }

            } catch (SQLException | IOException e) {
                e.printStackTrace();
            }

        }


    }
        public void cancel(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    public void addShak(int pid) throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("addshak.fxml"));
            Parent root = loader.load();
            com.example.demo.addshak serch = loader.getController();
            serch.setSecondController(this,pid);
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
