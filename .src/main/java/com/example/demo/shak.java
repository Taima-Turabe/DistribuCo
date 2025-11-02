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

public class shak implements Initializable {
    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";

    @FXML
    ObservableList<shakt> shaktt = FXCollections.observableArrayList();
    @FXML
    public TableView<shakt> tabel ; //*
    @FXML
    public javafx.scene.control.TableColumn<shakt, Integer> id; //**
    @FXML
    public javafx.scene.control.TableColumn<shakt, String> bank; //*
    @FXML
    public javafx.scene.control.TableColumn<shakt, String> date; //*
    @FXML
    public javafx.scene.control.TableColumn<shakt, String> status; //*
    @FXML
    public javafx.scene.control.TableColumn<shakt, Integer> voucherid; //**


    @FXML
    public JFXButton sea;


    @FXML
    public void initialize(URL location, ResourceBundle resources) {
        id.setCellValueFactory(new PropertyValueFactory<shakt, Integer>("id"));
        bank.setCellValueFactory(new PropertyValueFactory<shakt, String>("bank"));
        date.setCellValueFactory(new PropertyValueFactory<shakt, String>("date"));
        status.setCellValueFactory(new PropertyValueFactory<shakt, String>("status"));
        voucherid.setCellValueFactory(new PropertyValueFactory<shakt, Integer>("voucherid"));

        String sql="";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            if(logg.myclass.namer.equals("admin")) {
                sql = "select * from public.shkat";
            }
            else{
                sql = "SELECT s.*, p.* " +
                        "FROM public.shkat s " +
                        "JOIN public.receiptvoucher p ON  s.voucherid=p.id  WHERE p.employeeid = "+ UserSession.getSignInId();
            }
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()){
                shaktt.add(new shakt(
                        rs.getInt("shaknum"),
                        rs.getString("bank"),
                        rs.getString("date"),
                        rs.getInt("voucherid"),
                        rs.getString("status"),
                        tabel
                ));
                tabel.setItems(shaktt); // Set items after loading all data

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void refreshTable() {
        shaktt.clear();
        String sql="";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            if(logg.myclass.namer.equals("admin")){

                 sql = "SELECT s.*, p.* " +
                        "FROM public.shkat s " +
                        "JOIN public.receiptvoucher p ON s.voucherid = p.id WHERE employeeid = "+ UserSession.getSignInId();
            }
            else{

                sql = "select * from public.shkat ";
            }
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next()) {
                shaktt.add(new shakt(
                        rs.getInt("shaknumayhamayah"),
                        rs.getString("bank"),
                        rs.getString("date"),
                        rs.getInt("voucherid"),
                        rs.getString("status"),
                        tabel
                ));
                tabel.setItems(shaktt);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    @FXML

   public void filterAction( ActionEvent event) throws IOException{
        sea.setDisable(true);
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("filtershak.fxml"));
            Parent root = loader.load();
            filtershak serch = loader.getController();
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
    private DatePicker searchdate = new DatePicker();
    @FXML
    private JFXComboBox<String> searchVchsId= new JFXComboBox<String> ();
    @FXML
    private JFXComboBox<String>  searchBank= new JFXComboBox<String> ();
    @FXML
    private JFXComboBox<String>  searchStatus= new JFXComboBox<> ();


    @FXML
    private Label sal;
    boolean bool[]={false,false,false,false,false};

    @FXML
    protected void VchsIdFilter() throws IOException {
        Label newLabel = new Label(" " +
                "Voucher ID: ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchVchsId.getStyleClass().add("combo-box");
        box.getChildren().addAll(newLabel, searchVchsId);
        bool[0] = true;
        ObservableList<String> voucherIDs = FXCollections.observableArrayList();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            Statement stmt = conn.createStatement();
            String sql = "SELECT id FROM public.receiptvoucher"; // استعلام لجلب جميع الـ ID من جدول customer
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                voucherIDs.add(String.valueOf(rs.getInt("id")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        searchVchsId.setItems(voucherIDs);
    }
    protected void BankFilter() throws IOException {
        Label newLabel = new Label(" Bank : ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchBank.getStyleClass().add("combo-box");
        box.getChildren().addAll(newLabel, searchBank);
        bool[1] = true;
        searchBank.setItems(FXCollections.observableArrayList("Bank of Palestine","Arab Islamic Bank","Al Quds Bank","Safa Bank","Arab Bank","Bank of Jordan","The National Bank TNB"));

    }

    protected void StatusFilter() throws IOException {
        Label newLabel = new Label("Payment Method: ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchStatus.getStyleClass().add("combo-box");
        boxp.getChildren().addAll(newLabel, searchStatus);
        bool[2] = true;
        searchStatus.setItems(FXCollections.observableArrayList("Cashed","Not Cashed"));
    }
    protected void dateFilter() throws IOException {
        Label newLabel = new Label("Date: ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchdate.getStyleClass().add("date-picker");
        searchdate.setEditable(false);
        boxp.getChildren().addAll(newLabel, searchdate);
        bool[3] = true;
    }
    protected void clearHbox() throws IOException {
       box.getChildren().clear();
        boxp.getChildren().clear();
    }


    @FXML
    private void searchFilter() throws IOException{
        sal.setVisible(false);
        ObservableList<shakt> filteredList = FXCollections.observableArrayList();

            for (shakt payment : shaktt) {
                boolean matches = true;

                if (bool[0] && searchVchsId.getValue() != null) {
                    matches = matches && payment.getVoucherid() == Integer.parseInt(searchVchsId.getValue());
                }
                if (bool[1] && searchBank.getValue() != null) {
                    matches = matches && payment.getBank().equals(searchBank.getValue());
                }
                if (bool[2] && searchStatus.getValue() != null) {
                    matches = matches && payment.getStatus().equals(searchStatus.getValue());
                }
                if (bool[3] && searchdate.getValue() != null) {
                    matches = matches && payment.getDate().equals(searchdate.getValue().toString());
                }

                if (matches) {
                    filteredList.add(payment);
                }
            }
            tabel.setItems(filteredList);


    }


    @FXML
    private void clearFilter() {
        searchVchsId.setValue(null);
        searchdate.setValue(null);
        searchStatus.setValue(null);
        searchBank.setValue(null);
        tabel.setItems(shaktt);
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
