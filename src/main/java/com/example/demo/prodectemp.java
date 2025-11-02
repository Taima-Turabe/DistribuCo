package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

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
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import javax.swing.table.TableColumn;
import javax.xml.crypto.Data;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;
import javafx.scene.Node;

public class prodectemp implements Initializable {
    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    @FXML
    ObservableList<prodectclass> paymentList = FXCollections.observableArrayList();
    @FXML
    public TableView<prodectclass> tabel;
    @FXML
    public javafx.scene.control.TableColumn<prodectclass, Integer> id;
    @FXML
    public javafx.scene.control.TableColumn<prodectclass, String> name;
    @FXML
    public javafx.scene.control.TableColumn<prodectclass, Integer> amount;
    @FXML
    public javafx.scene.control.TableColumn<prodectclass, String> entrydate;
    @FXML
    public javafx.scene.control.TableColumn<prodectclass, String> supplirname;
    @FXML
    public javafx.scene.control.TableColumn<prodectclass, String> werehouse;
    @FXML
    public javafx.scene.control.TableColumn<prodectclass, Double> sellingprice;
    @FXML
    public javafx.scene.control.TableColumn<prodectclass, String> section;
    @FXML
    public JFXButton sea;

    @FXML
    public void initialize(URL location, ResourceBundle resources) {
        id.setCellValueFactory(new PropertyValueFactory<prodectclass, Integer>("id"));
        name.setCellValueFactory(new PropertyValueFactory<prodectclass, String>("name"));
        amount.setCellValueFactory(new PropertyValueFactory<prodectclass, Integer>("amount"));
        entrydate.setCellValueFactory(new PropertyValueFactory<prodectclass, String>("entrydate"));
        supplirname.setCellValueFactory(new PropertyValueFactory<prodectclass, String>("supplirname"));
        werehouse.setCellValueFactory(new PropertyValueFactory<prodectclass, String>("werehouse"));
        sellingprice.setCellValueFactory(new PropertyValueFactory<prodectclass, Double>("sellingprice"));
        section.setCellValueFactory(new PropertyValueFactory<prodectclass, String>("section"));
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            String sql = "select * from public.goods";
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next()){
                paymentList.add(new prodectclass(rs.getInt("id"), rs.getString("name"), rs.getString("supplirename"), rs.getString("entrydate"), rs.getInt("amount"), rs.getString("ware_house"),  rs.getDouble("sellingprice"),rs.getString("section"),tabel));
                tabel.setItems(paymentList);
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void refreshTable() {
        paymentList.clear();
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            String sql = "select * from public.goods";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                paymentList.add(new prodectclass(rs.getInt("id"), rs.getString("name"), rs.getString("supplirename"), rs.getString("entrydate"), rs.getInt("amount"), rs.getString("ware_house"),  rs.getDouble("sellingprice"),rs.getString("section"),tabel));
                tabel.setItems(paymentList);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }





    public void filterAction( ActionEvent event) throws IOException{
        sea.setDisable(true);
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("filterprod.fxml"));
            Parent root = loader.load();
            filterproemp serch = loader.getController();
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
    private TextField searchName = new TextField();
    @FXML
    private TextField searchSalary = new TextField();
    @FXML
    private TextField searchEmail= new TextField();
    @FXML
    private TextField searchType= new TextField();
    @FXML
    private Label sal;

    boolean bool[]={false,false,false,false};

    @FXML

    protected void nameFilter() throws IOException {
        Label newLabel = new Label(" Name ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchName.getStyleClass().add("text-fiel");
        box.getChildren().addAll(newLabel, searchName);
        bool[0]=true;
    }

    @FXML

    protected void amountFilter() throws IOException {
        Label newLabel = new Label("  Supplirename ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchSalary.getStyleClass().add("text-fiel");
        box.getChildren().addAll(newLabel, searchSalary);
        bool[1]=true;
    }
    protected void emailFilter() throws IOException {
        Label newLabel = new Label(" WereHouse ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchEmail.getStyleClass().add("text-fiel");
        boxp.getChildren().addAll(newLabel, searchEmail);
        bool[2]=true;
    }
    protected void typeFilter() throws IOException {
        Label newLabel = new Label("  Section ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchType.getStyleClass().add("text-fiel");
        boxp.getChildren().addAll(newLabel, searchType);
        bool[3]=true;
    }
    protected void clearHbox() throws IOException {
        box.getChildren().clear();
        boxp.getChildren().clear();
    }


    @FXML
    private void searchFilter() {
        ObservableList<prodectclass> filteredList = FXCollections.observableArrayList();
        boolean f= true;
        sal.setVisible(false);

        if (f) {

            for (prodectclass emp : paymentList) {
                boolean matches = true;

                if (bool[0]) {
                    matches = matches && emp.getName().contains(searchName.getText().trim());
                }
                if (bool[1]) {
                    matches = matches && String.valueOf(emp.getSupplirname()).equals(searchSalary.getText().trim());
                }
                if (bool[2]) {
                    matches = matches && emp.getWerehouse().equals(searchEmail.getText());
                }
                if (bool[3]) {
                    matches = matches && emp.getSection().equals(searchType.getText());
                }

                if (matches) {
                    filteredList.add(emp);
                }

            }

            tabel.setItems(filteredList);

        }
    }


    @FXML
    private void clearFilter() {
        searchName.clear();
        searchSalary.clear();
        searchEmail.clear();
        searchType.clear();

        tabel.setItems(paymentList);
    }
    @FXML
    private void cancell(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }




    public void home(ActionEvent event) throws IOException {
        menu(event,"homeemp.fxml");

    }
    public void prodect(ActionEvent event) throws IOException {
        menu(event,"prodectemp.fxml");

    }
    public void paymnt(ActionEvent event) throws IOException {

        menu(event,"paymentemp.fxml");
    }
    public void order(ActionEvent event) throws IOException {
        menu(event,"orderemp.fxml");

    }
    public void shak(ActionEvent event) throws IOException {
        menu(event,"shakemp.fxml");
    }
    public void custamers(ActionEvent event) throws IOException {
        menu(event,"custameremp.fxml");
    }
    public void logout(ActionEvent event) throws IOException {
        menu(event,"Tlogin.fxml");
    }
    public void menu(ActionEvent event,String cc) throws IOException {
        try {
            Parent secondRoot = FXMLLoader.load(getClass().getResource(cc));
            Scene newScene = new Scene(secondRoot);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(newScene);
        }
        catch (IOException e) {
            e.printStackTrace();

        }
    }

}

