package com.example.demo;

import com.example.demo.addOrder;
import com.example.demo.detailsList;
import com.example.demo.order;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class orderDetails implements Initializable {


    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";


    @FXML
    ObservableList<orderdatilssearch> dListt = FXCollections.observableArrayList();

    @FXML
    public TableView<orderdatilssearch> tabel ;
    @FXML
    public javafx.scene.control.TableColumn<orderdatilssearch, String> nameprodect;
    @FXML
    public javafx.scene.control.TableColumn<orderdatilssearch, Integer> amount; //*
    @FXML
    public javafx.scene.control.TableColumn<orderdatilssearch, Double> price; //*


    @FXML
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        nameprodect.setCellValueFactory(new PropertyValueFactory<orderdatilssearch, String>("name"));
        amount.setCellValueFactory(new PropertyValueFactory<orderdatilssearch, Integer>("amount"));
        price.setCellValueFactory(new PropertyValueFactory<orderdatilssearch, Double>("price"));
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url, user, password);
            int ab=order.numorder.num;
            Statement stmt = conn.createStatement();
            String sql = "SELECT od.*, g.* FROM orderdetails od JOIN goods g ON od.prodectid = g.id WHERE od.orderid = " + ab;
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                dListt.add(new orderdatilssearch(rs.getString("name"),rs.getDouble("price"),rs.getInt("amount"),tabel));
            }
            tabel.setItems(dListt);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
    /*public void refreshTable() {
        dListt.clear();
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM public.orderdetails WHERE orderid = " + UserSession.getOrderId());
            while (rs.next()) {
                dListt.add(new detailsList(
                        rs.getInt("orderdetailsid"),
                        rs.getDouble("price"),
                        rs.getInt("amount"),
                        rs.getInt("prodectid"),
                        table
                ));
                table.setItems(dListt);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private Label prod;
    @FXML
    private Label am;
    @FXML
    private Button add;
    double totalorder = 0.0;
    @FXML
    TextField total;
    @FXML
    private Label errorAmount;

    public void addDetails(ActionEvent event) {
        errorAmount.setVisible(false);
        add.setDisable(false);
        am.setVisible(false);
        prod.setVisible(false);
        boolean f = true;
        total.setText(totalorder + " $");
        String amountt = amountF.getText();
        if (!amountt.matches("\\d+") || amount.getText() == null) {
            f = false;
            am.setVisible(true);
        }
        String prodid = prodect.getValue();
        if (prodect.getValue() != null && !prodect.getValue().equals("Select an Option")) {
            prodid = prodect.getValue();
        } else {
            f = false;
            prod.setVisible(true);
        }

        if (f) {
            double tprice = 0.0;
            int newAmount = 0, oldAmount = 0;

            String sql1 = "SELECT * FROM goods WHERE id = ?";
            try (Connection conn = DriverManager.getConnection(url, user, password);
                 PreparedStatement pstmt = conn.prepareStatement(sql1)) {

                // Set the goodsId parameter in the SQL query
                pstmt.setInt(1, Integer.parseInt(prodid));

                // Execute the query
                ResultSet rs = pstmt.executeQuery();

                // Retrieve the price from the result set
                if (rs.next()) {
                    tprice = rs.getDouble("sellingprice");
                    oldAmount = rs.getInt("amount");
                    System.out.println(oldAmount);

                }
            } catch (SQLException e) {
                e.printStackTrace(); // Handle exceptions (could log or rethrow as appropriate)
            }
            double totprace = Double.parseDouble(amountt) * tprice;
            totalorder += totprace;
            newAmount = oldAmount - Integer.parseInt(amountt);
            System.out.println(newAmount);

            if (oldAmount >= Integer.parseInt(amountt)) {

                String sql = "INSERT INTO public.orderdetails(\n" +
                        "\t price, amount, prodectid, orderid)" +
                        " VALUES ('" + totprace + "', '" + amountt + "', '" + prodid + "', '" + UserSession.getOrderId() + "')";


                String sql2 = "UPDATE goods SET amount = ? WHERE id = ?";
                try (Connection conn = DriverManager.getConnection(url, user, password);
                     PreparedStatement pstmt = conn.prepareStatement(sql2)) {

                    pstmt.setInt(1, newAmount);
                    pstmt.setInt(2, Integer.parseInt(prodid));

                    int affectedRows = pstmt.executeUpdate();

                } catch (SQLException e) {
                    e.printStackTrace(); // Handle exceptions (could log or rethrow as appropriate)
                }

                String sql3 = "UPDATE \"order\" SET totalprice = ? WHERE id = ?";
                try (Connection conn = DriverManager.getConnection(url, user, password);
                     PreparedStatement pstmt = conn.prepareStatement(sql3)) {

                    pstmt.setDouble(1, totalorder);
                    pstmt.setInt(2, UserSession.getOrderId());

                    int affectedRows = pstmt.executeUpdate();

                } catch (SQLException e) {
                    e.printStackTrace(); // Handle exceptions (could log or rethrow as appropriate)
                }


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


                    detailsList detailslist = new detailsList(generatedId, 0.0, Integer.parseInt(amountt), UserSession.getSignInId(), table);
                    dListt.add(detailslist);
                    table.setItems(dListt);
                    table.refresh();
                    refreshTable();
                    amountF.setText("");
                    prodect.setValue("Select an Option");
                    total.setText(totalorder + " $");

                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            } else {
                totalorder -= totprace;
                errorAmount.setVisible(true);
            }
        }

    }


    @FXML
    public void save(ActionEvent event) {
        String sql4 = "UPDATE customer SET dept = dept + ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql4)) {

            pstmt.setDouble(1, totalorder);
            pstmt.setInt(2, o.gerCid());

            int affectedRows = pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace(); // Handle exceptions (could log or rethrow as appropriate)
        }
        orderrr.refreshTable();
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    public void cancel(ActionEvent event) {
        int a = orderrr.orderListt.size();
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url, user, password);

            // Loop through the orders in reverse order
            for (int i = a - 1; i >= 0; i--) {
                orderList firstpay = orderrr.orderListt.get(i);

                try {
                    String selectSql = "SELECT prodectid, amount FROM orderdetails WHERE orderid = ?";
                    String updateGoodsSql = "UPDATE goods SET amount = amount + ? WHERE id = ?";
                    String deleteSql = "DELETE FROM orderdetails WHERE orderid = ?";

                    try (PreparedStatement selectStmt = conn.prepareStatement(selectSql);
                         PreparedStatement updateGoodsStmt = conn.prepareStatement(updateGoodsSql);
                         PreparedStatement deleteStmt = conn.prepareStatement(deleteSql)) {

                        selectStmt.setInt(1, UserSession.getOrderId());
                        ResultSet rs = selectStmt.executeQuery();

                        while (rs.next()) {
                            int goodsId = rs.getInt("prodectid");
                            int amount = rs.getInt("amount");

                            updateGoodsStmt.setInt(1, amount);
                            updateGoodsStmt.setInt(2, goodsId);
                            updateGoodsStmt.executeUpdate();
                        }

                        deleteStmt.setInt(1, UserSession.getOrderId());
                        deleteStmt.executeUpdate();

                    } catch (SQLException e) {
                        e.printStackTrace();
                    }

                    // Delete from order
                    String sql2 = "DELETE FROM public.order WHERE id = ?";
                    PreparedStatement pstmt2 = conn.prepareStatement(sql2);
                    pstmt2.setInt(1, UserSession.getOrderId());
                    pstmt2.executeUpdate();
                    pstmt2.close();


                    orderrr.orderListt.remove(firstpay);
                } catch (SQLException e) {
                    throw new RuntimeException("Error while deleting order", e);
                }
            }
            orderrr.refreshTable();
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.close();

        } catch (SQLException e) {
            throw new RuntimeException("Database connection error", e);
        } finally {
            // Close the connection
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    throw new RuntimeException("Error closing connection", e);
                }
            }
        }
    }
}

//view
   /* @FXML
    public void addDetails(ActionEvent event){
        try{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("final_order.fxml"));
        Parent secondRoot = loader.load();

        finalOrder finalorder = loader.getController();
        // Pass the username to the second window
        //finalorder.passCusDate(customerid,date);
        Stage stage = new Stage();
        stage.initStyle(StageStyle.UNDECORATED);
        stage.setX(565);
        stage.setY(150);
        stage.setScene(new Scene(secondRoot));
        stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }*/


