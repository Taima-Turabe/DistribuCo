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

public class prodect implements Initializable {
    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    @FXML
    ObservableList<prodectt> paymentList = FXCollections.observableArrayList();
    @FXML
    public javafx.scene.control.TableColumn<prodectt, JFXCheckBox> delet;
    @FXML
    public TableView<prodectt> tabel;
    @FXML
    public javafx.scene.control.TableColumn<prodectt, Integer> id;
    @FXML
    public javafx.scene.control.TableColumn<prodectt, String> name;
    @FXML
    public javafx.scene.control.TableColumn<prodectt, Integer> amount;
    @FXML
    public javafx.scene.control.TableColumn<prodectt, String> entrydate;
    @FXML
    public javafx.scene.control.TableColumn<prodectt, String> supplirname;
    @FXML
    public javafx.scene.control.TableColumn<prodectt, String> werehouse;
    @FXML
    public javafx.scene.control.TableColumn<prodectt, Double> purchaseprice;
    @FXML
    public javafx.scene.control.TableColumn<prodectt, Double> sellingprice;
    @FXML
    public javafx.scene.control.TableColumn<prodectt, String> section;
    @FXML
    public JFXButton sea;

    @FXML
    public void initialize(URL location, ResourceBundle resources) {
        delet.setCellValueFactory(new PropertyValueFactory<prodectt, JFXCheckBox>("delete"));
        id.setCellValueFactory(new PropertyValueFactory<prodectt, Integer>("id"));
        name.setCellValueFactory(new PropertyValueFactory<prodectt, String>("name"));
        amount.setCellValueFactory(new PropertyValueFactory<prodectt, Integer>("amount"));
        entrydate.setCellValueFactory(new PropertyValueFactory<prodectt, String>("entrydate"));
        supplirname.setCellValueFactory(new PropertyValueFactory<prodectt, String>("supplirname"));
        werehouse.setCellValueFactory(new PropertyValueFactory<prodectt, String>("werehouse"));
        purchaseprice.setCellValueFactory(new PropertyValueFactory<prodectt, Double>("purchaseprice"));
        sellingprice.setCellValueFactory(new PropertyValueFactory<prodectt, Double>("sellingprice"));
        section.setCellValueFactory(new PropertyValueFactory<prodectt, String>("section"));
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            String sql = "select * from public.goods";
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next()){
                paymentList.add(new prodectt(new JFXCheckBox(),rs.getInt("id"), rs.getString("name"), rs.getString("supplirename"), rs.getString("entrydate"), rs.getInt("amount"), rs.getString("ware_house"), rs.getDouble("purchaseprice"), rs.getDouble("sellingprice"),rs.getString("section"),tabel));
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
                paymentList.add(new prodectt(new JFXCheckBox(),rs.getInt("id"), rs.getString("name"), rs.getString("supplirename"), rs.getString("entrydate"), rs.getInt("amount"), rs.getString("ware_house"), rs.getDouble("purchaseprice"), rs.getDouble("sellingprice"),rs.getString("section"),tabel));
                tabel.setItems(paymentList);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void add( ActionEvent event) throws IOException{
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("addpro.fxml"));
            Parent root = loader.load();
            addpro serch = loader.getController();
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("editpro.fxml"));
            Parent root = loader.load();
            editpro serch = loader.getController();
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("filterprod.fxml"));
            Parent root = loader.load();
            filterpro serch = loader.getController();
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
        ObservableList<prodectt> filteredList = FXCollections.observableArrayList();
        boolean f= true;
        sal.setVisible(false);

        if (f) {

            for (prodectt emp : paymentList) {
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
    protected void delete(ActionEvent event) throws IOException {

        int a=paymentList.size();
        for(int i=a-1;i>=0;i--) {
            prodectt firstgoods = paymentList.get(i);
            if(firstgoods.getDelete().isSelected()) {
                try {
                    String sql="delete from goods where id="+firstgoods.getId();
                    Connection conn = DriverManager.getConnection(url, user, password);
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.executeUpdate();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                paymentList.remove(firstgoods);
                tabel.setItems(FXCollections.observableArrayList(paymentList));
            }
        }

    }

    public void home(ActionEvent event) throws IOException {
        menu(event,"home.fxml");

    }
    public void employy(ActionEvent event) throws IOException {
        menu(event,"employy.fxml");

    }
    public void prodect(ActionEvent event) throws IOException {
        menu(event,"prodect.fxml");

    }
    public void paymnt(ActionEvent event) throws IOException {
        menu(event,"payment.fxml");

    }
    public void order(ActionEvent event) throws IOException {

        menu(event,"order.fxml");
    }
    public void cars(ActionEvent event) throws IOException {
        menu(event,"car.fxml");

    }
    public void shak(ActionEvent event) throws IOException {
        menu(event,"shak.fxml");
    }
    public void custamers(ActionEvent event) throws IOException {
        menu(event,"custamer.fxml");

    }
    public void logout(ActionEvent event) throws IOException {
        menu(event,"custamer.fxml");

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

