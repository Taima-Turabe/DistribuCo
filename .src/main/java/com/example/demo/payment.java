package com.example.demo;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import com.jfoenix.controls.JFXComboBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class payment implements Initializable {
    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    @FXML
    ObservableList<paymentlist> paymentListt = FXCollections.observableArrayList();
    @FXML
    public javafx.scene.control.TableColumn<paymentlist, JFXCheckBox> delet;
    @FXML
    public TableView<paymentlist> tabel ; //*
    @FXML
    public javafx.scene.control.TableColumn<paymentlist, Integer> id; //**
    @FXML
    public javafx.scene.control.TableColumn<paymentlist, String> Vmethod; //*
    @FXML
    public javafx.scene.control.TableColumn<paymentlist, String> date; //*
    @FXML
    public javafx.scene.control.TableColumn<paymentlist, Double> amount;
    @FXML
    public javafx.scene.control.TableColumn<paymentlist, String> customername;
    @FXML
    public javafx.scene.control.TableColumn<paymentlist, String> employeename;
    @FXML
    public javafx.scene.control.TableColumn<paymentlist, Integer> customerid; //*
    @FXML
    public javafx.scene.control.TableColumn<paymentlist, Integer> employeeid; //*

    @FXML
    public JFXButton sea;
    String fxmlFile="";

    @FXML
    public void initialize(URL location, ResourceBundle resources) {
        fxmlFile=logg.myclass.namer;
        if (fxmlFile.equals("admin")) {
            delet.setCellValueFactory(new PropertyValueFactory<paymentlist, JFXCheckBox>("delete"));
        }
        id.setCellValueFactory(new PropertyValueFactory<paymentlist, Integer>("id"));
        Vmethod.setCellValueFactory(new PropertyValueFactory<paymentlist, String>("Vmethod"));
        date.setCellValueFactory(new PropertyValueFactory<paymentlist, String>("date"));
        amount.setCellValueFactory(new PropertyValueFactory<paymentlist, Double>("amount"));
        customername.setCellValueFactory(new PropertyValueFactory<paymentlist, String>("cusname"));
        employeename.setCellValueFactory(new PropertyValueFactory<paymentlist, String>("empname"));
        customerid.setCellValueFactory(new PropertyValueFactory<paymentlist, Integer>("customerid"));
        employeeid.setCellValueFactory(new PropertyValueFactory<paymentlist, Integer>("employeeid"));

        ResultSet rs=null;
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {
            if(fxmlFile.equals("admin")) {
                String sql = "SELECT rv.*, e.* AS employee, c.* AS customer " +
                        "FROM public.receiptvoucher rv " +
                        "JOIN public.employee e ON rv.employeeid = e.id " +
                        "JOIN public.customer c ON rv.customerid = c.id";

                 rs = stmt.executeQuery(sql);
            }
            else{
                String sql = "SELECT rv.*, e.* AS employee, c.* AS customer " +
                        "FROM public.receiptvoucher rv " +
                        "JOIN public.employee e ON rv.employeeid = e.id " +
                        "JOIN public.customer c ON rv.customerid = c.id WHERE e.id = "+UserSession.getSignInId();

                rs = stmt.executeQuery(sql);
            }
            while (rs.next()) {
                String namecus = rs.getString("firstname") + " " + rs.getString("secondname") + " " + rs.getString("therdname");
                String nameemp = rs.getString("first_name") + " " + rs.getString("second_name") + " " + rs.getString("therd_name");

                paymentListt.add(new paymentlist(
                        new JFXCheckBox(),
                        rs.getInt("id"),
                        rs.getDouble("amount"),
                        rs.getString("vouchermethos"),
                        rs.getString("date"),
                        namecus,
                        nameemp,
                        rs.getInt("customerid"),
                        rs.getInt("employeeid"),
                        tabel
                ));
            }

            tabel.setItems(paymentListt);

        }



        catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void refreshTable() {
        paymentListt.clear();
        ResultSet rs=null;
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            if(fxmlFile.equals("admin")) {
                String sql = "SELECT rv.*, e.* AS employee, c.* AS customer " +
                        "FROM public.receiptvoucher rv " +
                        "JOIN public.employee e ON rv.employeeid = e.id " +
                        "JOIN public.customer c ON rv.customerid = c.id";

                rs = stmt.executeQuery(sql);
            }
            else{
                String sql = "SELECT rv.*, e.* AS employee, c.* AS customer " +
                        "FROM public.receiptvoucher rv " +
                        "JOIN public.employee e ON rv.employeeid = e.id " +
                        "JOIN public.customer c ON rv.customerid = c.id WHERE e.id = "+UserSession.getSignInId();

                rs = stmt.executeQuery(sql);
            }


            while(rs.next()){
                String namecus = rs.getString("firstname")+" "+rs.getString("secondname")+" "+rs.getString("therdname");
                String nameemp = rs.getString("first_name")+" "+rs.getString("second_name")+" "+rs.getString("therdname");
                paymentListt.add(new paymentlist(
                        new JFXCheckBox(),
                        rs.getInt("id"),
                        rs.getDouble("amount"),
                        rs.getString("vouchermethos"),
                        rs.getString("date"),
                        namecus,nameemp,
                        rs.getInt("customerid"),
                        rs.getInt("employeeid"),
                        tabel
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void add( ActionEvent event) throws IOException{
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("addpay.fxml"));
            Parent root = loader.load();
            com.example.demo.addpay serch = loader.getController();
            serch.setFirstController(this);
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







    public void edit( ActionEvent event) throws IOException{
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("editpay.fxml"));
            Parent root = loader.load();
            com.example.demo.editpay serch = loader.getController();
            serch.setmainController(this);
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

    public void filterAction( ActionEvent event) throws IOException{
        sea.setDisable(true);
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("filterpay.fxml"));
            Parent root = loader.load();
            filterpay serch = loader.getController();
            serch.setFirstController(this);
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

    @FXML
    private HBox box ;
    @FXML
    private HBox boxp ;
    @FXML
    private TextField searchAmount = new TextField();
    @FXML
    private DatePicker searchdate = new DatePicker();
    @FXML
    private JFXComboBox<String> searchCusId= new JFXComboBox<String> ();
    @FXML
    private JFXComboBox<String>  searchEmpId= new JFXComboBox<String> ();
    @FXML
    private JFXComboBox<String>  searchPayMethod= new JFXComboBox<> ();


    @FXML
    private Label sal;

    boolean bool[]={false,false,false,false,false};

    @FXML
    protected void amountFilter() throws IOException {
        Label newLabel = new Label("   Amount: ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchAmount.getStyleClass().add("text-field");
        box.getChildren().addAll(newLabel, searchAmount);
        bool[0] = true;
    }
    @FXML

    protected void cidFilter() throws IOException {
        Label newLabel = new Label("Customer ID: ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchCusId.getStyleClass().add("combo-box");
        box.getChildren().addAll(newLabel, searchCusId);
        bool[1] = true;
        ObservableList<String> customerIDs = FXCollections.observableArrayList();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            Statement stmt = conn.createStatement();
                String sql = "SELECT id FROM public.customer";

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                customerIDs.add(String.valueOf(rs.getInt("id")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        searchCusId.setItems(customerIDs);
    }
    protected void eidFilter() throws IOException {
        Label newLabel = new Label("Employee ID: ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchEmpId.getStyleClass().add("combo-box");
        boxp.getChildren().addAll(newLabel, searchEmpId);
        bool[2] = true;
        ObservableList<String> EmployeeIDs = FXCollections.observableArrayList();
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

        searchEmpId.setItems(EmployeeIDs);
    }

    protected void MtypeFilter() throws IOException {
        Label newLabel = new Label("Payment Method: ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchPayMethod.getStyleClass().add("combo-box");
        boxp.getChildren().addAll(newLabel, searchPayMethod);
        bool[3] = true;
        searchPayMethod.setItems(FXCollections.observableArrayList("shak","kash"));
    }
    protected void dateFilter() throws IOException {
        Label newLabel = new Label("Date: ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchdate.getStyleClass().add("date-picker");
        searchdate.setEditable(false);
        boxp.getChildren().addAll(newLabel, searchdate);
        bool[4] = true;
    }
    protected void clearHbox() throws IOException {
       box.getChildren().clear();
        boxp.getChildren().clear();
    }


    @FXML
    private void searchFilter() throws IOException{
        sal.setVisible(false);
        ObservableList<paymentlist> filteredList = FXCollections.observableArrayList();
        boolean isValid = true;

        if (bool[0] && !searchAmount.getText().isEmpty()) {
            try {
                double amount = Double.parseDouble(searchAmount.getText().trim());
            } catch (NumberFormatException e) {
                isValid = false;
                sal.setVisible(true);
            }
        }

        if (isValid) {
            for (paymentlist payment : paymentListt) {
                boolean matches = true;

                if (bool[0] && !searchAmount.getText().equals("")) {
                    matches = matches && payment.getAmount() == Double.parseDouble(searchAmount.getText().trim());
                }
                if (bool[1] && searchCusId.getValue() != null) {
                    matches = matches && payment.getCustomerid() == Integer.parseInt(searchCusId.getValue());
                }
                if (bool[2] && searchEmpId.getValue() != null) {
                    matches = matches && payment.getEmployeeid() == Integer.parseInt(searchEmpId.getValue());
                }
                if (bool[3] && searchPayMethod.getValue() != null) {
                    matches = matches && payment.getVmethod().equals(searchPayMethod.getValue());
                }
                if (bool[4] && searchdate.getValue() != null) {
                    matches = matches && payment.getDate().equals(searchdate.getValue().toString());
                }

                if (matches) {
                    filteredList.add(payment);
                }
            }
            tabel.setItems(filteredList);
        }

    }


    @FXML
    private void clearFilter() {
        searchAmount.clear();
        searchdate.setValue(null);
        searchCusId.setValue(null);
        searchEmpId.setValue(null);
        searchPayMethod.setValue(null);

        tabel.setItems(paymentListt);
    }



    @FXML
    protected void delete(ActionEvent event) throws IOException {

       int a=paymentListt.size();
        for(int i=a-1;i>=0;i--) {
            paymentlist firstpay = paymentListt.get(i);
            if(firstpay.getDelete().isSelected()) {
                try {
                    String sql="delete from shkat where voucherid="+ firstpay.getId();
                    Connection conn = DriverManager.getConnection(url, user, password);
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.executeUpdate();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                try {
                    String sql="delete from receiptvoucher where id="+firstpay.getId();
                    Connection conn = DriverManager.getConnection(url, user, password);
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.executeUpdate();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

                paymentListt.remove(firstpay);
                tabel.setItems(FXCollections.observableArrayList(paymentListt));
            }
        }

    }

    public void home(ActionEvent event) throws IOException {
        if(logg.myclass.namer.equals("admin")) {
            menu(event, "home.fxml");
        }
        else{
            menu(event, "homeemp.fxml");
        }
    }
    public void employy(ActionEvent event) throws IOException {
        if(logg.myclass.namer.equals("admin")) {
            menu(event, "employy.fxml");
        }
        else{
            menu(event, "employyemp.fxml");
        }
    }
    public void prodect(ActionEvent event) throws IOException {
        if(logg.myclass.namer.equals("admin")) {
            menu(event, "prodect.fxml");
        }
        else {
            menu(event, "prodectemp.fxml");
        }

    }
    public void paymnt(ActionEvent event) throws IOException {
        if(logg.myclass.namer.equals("admin")) {
            menu(event, "payment.fxml");
        }
        else{

            menu(event, "paymentemp.fxml");
        }
    }
    public void order(ActionEvent event) throws IOException {
        if(logg.myclass.namer.equals("admin")) {
            menu(event, "order.fxml");
        }
        else {
            menu(event, "orderemp.fxml");
        }
    }
    public void cars(ActionEvent event) throws IOException {
        if(logg.myclass.namer.equals("admin")) {
            menu(event, "car.fxml");
        }
        else{
            menu(event, "caremp.fxml");
        }

    }
    public void shak(ActionEvent event) throws IOException {
        if(logg.myclass.namer.equals("admin")) {
            menu(event, "shak.fxml");
        }
        else {
            menu(event, "shakemp.fxml");
        }
    }
    public void custamers(ActionEvent event) throws IOException {
        if(logg.myclass.namer.equals("admin")) {
            menu(event, "custamer.fxml");
        }
        else{
            menu(event, "custameremp.fxml");
        }

    }
    public void logout(ActionEvent event) throws IOException {

        menu(event,"Tlogin.fxml");

    }



    @FXML
    private void menu (ActionEvent event, String fxmlFile) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.centerOnScreen(); // Center the window on the screen
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
