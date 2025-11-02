package com.example.demo;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class addOrder {
    protected order orderr;

    protected void setMainController(order ord) {
        orderr = ord;
    }

    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    @FXML
    TableView<detailsList> table;
    @FXML
    TableColumn<detailsList, JFXCheckBox> check;
    @FXML
    TableColumn<detailsList, Integer> id;
    @FXML
    TableColumn<detailsList, String> namepro;
    @FXML
    TableColumn<detailsList, Integer> prodectid;
    @FXML
    TableColumn<detailsList, Integer> amount;
    @FXML
    TableColumn<detailsList, Double> totalprice;
    @FXML
    JFXComboBox<String> prodectt;
    @FXML
    JFXTextField amountf;
    @FXML
    Label prod;
    @FXML
    Label am;
    @FXML
    Label erroramount;
    @FXML
    Label am1;
    @FXML
    private TextField totalp;
    @FXML
    private JFXComboBox <String> cid;
    @FXML
    JFXButton add;
    ObservableList<detailsList> List = FXCollections.observableArrayList();

    public void initialize() throws SQLException {
        check.setCellValueFactory(new PropertyValueFactory<detailsList, JFXCheckBox>("check"));
        id.setCellValueFactory(new PropertyValueFactory<detailsList, Integer>("id"));
        namepro.setCellValueFactory(new PropertyValueFactory<detailsList, String>("namepro"));
        totalprice.setCellValueFactory(new PropertyValueFactory<detailsList, Double>("totalprice"));
        amount.setCellValueFactory(new PropertyValueFactory<detailsList, Integer>("amount"));
        prodectid.setCellValueFactory(new PropertyValueFactory<detailsList, Integer>("prodectid"));
        ObservableList<String> pro = FXCollections.observableArrayList();
        ObservableList<String> pro1 = FXCollections.observableArrayList();
        Connection conn = DriverManager.getConnection(url, user, password);
        Statement stmt = conn.createStatement();
        String sql = "select id from public.goods";
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            pro.add(rs.getString("id"));
        }
        prodectt.setItems(pro);
        String sql1 = "select id from public.customer";
        Statement stmt1 = conn.createStatement();
        ResultSet rs1 = stmt1.executeQuery(sql1);
        while (rs1.next()) {
            pro1.add(String.valueOf(rs1.getInt("id")));
        }
         cid.setItems(pro1);
    }

    int aa;
    Boolean bol = true;
    int acou = 1;
    Double total = 0.0;
    Double profet=0.0;
    int coun=0;
    @FXML
    public void addDetails(ActionEvent event) throws SQLException {

        prod.setVisible(false);
        am.setVisible(false);
        erroramount.setVisible(false);
        Boolean bol = true;
        Connection conn = DriverManager.getConnection(url, user, password);
        Statement stmt = conn.createStatement();
        if (prodectt.getValue() == null || !(prodectt.getValue().matches("\\d+"))) {
            prod.setVisible(true);
            bol = false;
        }
        if (amountf.getText() == null || !(amountf.getText().matches("\\d+"))) {
            am.setVisible(true);
            bol = false;
        }
        ResultSet rs = null;
        if (bol) {
            coun++;
            add.setDisable(false);
            String sql = "select * from public.goods where id=" + Integer.parseInt(prodectt.getValue());
            rs = stmt.executeQuery(sql);
            if (rs.next()) {
                aa = rs.getInt("amount");
            }
            if (Integer.parseInt(amountf.getText()) > aa) {
                erroramount.setVisible(true);
                bol = false;
            }
        }
        if (bol) {
            Double cc= Integer.parseInt(amountf.getText()) * rs.getDouble("sellingprice");
            List.add( new detailsList(new JFXCheckBox(), acou++, rs.getString("name"), (Integer.parseInt(amountf.getText()) * rs.getDouble("sellingprice")), Integer.parseInt(amountf.getText()), Integer.parseInt(prodectt.getValue()), table));
            total+=cc;
            profet+=(cc-Integer.parseInt(amountf.getText()) * (rs.getDouble("purchaseprice")));
            totalp.setText(String.valueOf(total));
            table.setItems(List);
            prodectt.getSelectionModel().clearSelection();
            amountf.clear();
        }


    }

    @FXML
    public void view(ActionEvent event) throws IOException {
        Parent secondRoot = FXMLLoader.load(getClass().getResource("viewprodect.fxml"));
        Stage newWindow = new Stage();
        newWindow.setScene(new Scene(secondRoot));
        newWindow.show();
    }
    public void cancel(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    public void delete(ActionEvent event) throws IOException, SQLException {
        Connection conn = DriverManager.getConnection(url, user, password);
        int a=List.size();
        for(int i=a-1;i>=0;i--) {
            detailsList firstEmployee = List.get(i);
            String sql="select * from public.goods where id="+firstEmployee.getProdectid();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            if(firstEmployee.getCheck().isSelected()) {
                coun--;
                total-=firstEmployee.getTotalprice();
                totalp.setText(total.toString());
                if(rs.next()) {
                    profet -= (firstEmployee.getTotalprice() - (rs.getDouble("purchaseprice")*firstEmployee.getAmount()));
                }
                List.remove(firstEmployee);
                table.setItems(FXCollections.observableArrayList(List));
            }

        }
        if(coun==0) {
            add.setDisable(true);
        }

    }
    public void save(ActionEvent event) throws IOException, SQLException {
        boolean to=true;
        if (cid.getValue() == null ) {
            am1.setVisible(true);
            to = false;
        }
        if(to) {
            int idd=0;
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            int id = UserSession.getSignInId();
            int aw=Integer.parseInt(cid.getValue());
            String sql = "INSERT INTO public.order (employeeid, customerid, status, totalprice,profit) VALUES (" + id + ", " + aw + ", 'ready', " + total +"," +profet +")";
            stmt.executeUpdate(sql, Statement.RETURN_GENERATED_KEYS);
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                idd= rs.getInt(1);
            }
            for(int i=0;i<List.size();i++) {
                Statement stmt3 = conn.createStatement();
                detailsList pp=List.get(i);
                String sql1 = "INSERT INTO public.orderdetails (orderid, prodectid, amount, price) VALUES (" + idd + ", " + pp.getProdectid() + ", " + pp.getAmount() + ", " + pp.getTotalprice() + ")";
                stmt3.executeUpdate(sql1);
                Statement stmt4 = conn.createStatement();
                String sql4 = "UPDATE public.goods SET amount = amount - " + pp.getAmount() + " WHERE id = " + pp.getProdectid();
                stmt4.executeUpdate(sql4);

            }
            Statement stmt1 = conn.createStatement();
            String sql1 = "SELECT first_name, second_name, therd_name FROM public.employee WHERE id = " + UserSession.getSignInId();
            ResultSet rs1 = stmt1.executeQuery(sql1);
            Statement stmt2 = conn.createStatement();

            String sql2 = "SELECT firstname, secondname, therdname FROM public.customer WHERE id = " + Integer.parseInt(cid.getValue());
            ResultSet rs2 = stmt2.executeQuery(sql2);
            String namecus = "";
            String nameemp = "";
            if (rs2.next()) {
                namecus = rs2.getString("firstname") + " " + rs2.getString("secondname") + " " + rs2.getString("therdname");
            }
            if (rs1.next()) {
                nameemp = rs1.getString("first_name") + " " + rs1.getString("second_name") + " " + rs1.getString("therd_name");
            }
            Statement stmt3 = conn.createStatement();
            String sql3 = "SELECT * FROM public.order WHERE id = " + idd;
            ResultSet rs3 = stmt3.executeQuery(sql3);
            if(rs3.next()) {
                orderr.paymentList.add(new orderr(new JFXCheckBox(), idd, namecus, nameemp, rs3.getString("date"), rs3.getDouble("totalprice"),rs.getDouble("profit"), rs3.getInt("employeeid"), rs3.getInt("customerid"), rs3.getString("status"), orderr.tabel));
                orderr.refreshTable();
            }
            Statement stmt4 = conn.createStatement();
            String sql4 = "UPDATE public.customer SET dept = dept + "+total +" WHERE id = "+Integer.parseInt(cid.getValue());
            stmt4.executeUpdate(sql4);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        }
    }


}
