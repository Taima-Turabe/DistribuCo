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

import javax.swing.*;
import javax.swing.table.TableColumn;
import javax.xml.crypto.Data;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;
import javafx.scene.Node;

public class custamer implements Initializable {
    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    @FXML
    ObservableList<custamerr> paymentList = FXCollections.observableArrayList();
    @FXML
    public javafx.scene.control.TableColumn<custamerr, JFXCheckBox> delet;
    @FXML
    public TableView<custamerr> tabel;
    @FXML
    public javafx.scene.control.TableColumn<custamerr, Integer> id;
    @FXML
    public javafx.scene.control.TableColumn<custamerr, String> name;
    @FXML
    public javafx.scene.control.TableColumn<custamerr, Integer> phonenum;
    @FXML
    public javafx.scene.control.TableColumn<custamerr, String> city;
    @FXML
    public javafx.scene.control.TableColumn<custamerr, String> street;
    @FXML
    public javafx.scene.control.TableColumn<custamerr, Double> dept;
    @FXML
    public JFXButton sea;



    @FXML
    public void initialize(URL location, ResourceBundle resources) {
        delet.setCellValueFactory(new PropertyValueFactory<custamerr, JFXCheckBox>("delete"));
        id.setCellValueFactory(new PropertyValueFactory<custamerr, Integer>("id"));
        name.setCellValueFactory(new PropertyValueFactory<custamerr, String>("name"));
        phonenum.setCellValueFactory(new PropertyValueFactory<custamerr, Integer>("phonenum"));
        city.setCellValueFactory(new PropertyValueFactory<custamerr, String>("city"));
        street.setCellValueFactory(new PropertyValueFactory<custamerr, String>("street"));
        dept.setCellValueFactory(new PropertyValueFactory<custamerr, Double>("dept"));
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            String sql = "select * from public.customer";
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next()){
                String name = rs.getString("firstname")+" "+rs.getString("secondname")+" "+rs.getString("therdname");
                paymentList.add(new custamerr(new JFXCheckBox(),rs.getInt("id"), name,rs.getInt("phonenum"), rs.getString("address_city"), rs.getString("address_street"),rs.getDouble("dept"),tabel));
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
            String sql = "select * from public.customer";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                String name = rs.getString("firstname") + " " + rs.getString("secondname") + " " + rs.getString("therdname");
                paymentList.add(new custamerr(new JFXCheckBox(),rs.getInt("id"), name,rs.getInt("phonenum"), rs.getString("address_city"), rs.getString("address_street"),rs.getDouble("dept"),tabel));
                tabel.setItems(paymentList);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void add( ActionEvent event) throws IOException{
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("addcus.fxml"));
            Parent root = loader.load();
            addcus serch = loader.getController();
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("editcus.fxml"));
            Parent root = loader.load();
            editcus serch = loader.getController();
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("filtercus.fxml"));
            Parent root = loader.load();
            filtercus serch = loader.getController();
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
        Label newLabel = new Label("  Dept ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchSalary.getStyleClass().add("text-fiel");
        box.getChildren().addAll(newLabel, searchSalary);
        bool[1]=true;
    }
    protected void emailFilter() throws IOException {
        Label newLabel = new Label(" City ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchEmail.getStyleClass().add("text-fiel");
        boxp.getChildren().addAll(newLabel, searchEmail);
        bool[2]=true;
    }
    protected void typeFilter() throws IOException {
        Label newLabel = new Label("  Phone Number ");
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
        ObservableList<custamerr> filteredList = FXCollections.observableArrayList();
        boolean f= true;
        sal.setVisible(false);
        if (!searchSalary.getText().matches("\\d+") && bool[1]==true ) {
            f =false;
            sal.setVisible(true);
        }
        if (f) {

            for (custamerr emp : paymentList) {
                boolean matches = true;

                if (bool[0]) {
                    matches = matches && emp.getName().contains(searchName.getText().trim());
                }
                if (bool[1]) {
                    matches = matches && emp.getDept() == Double.parseDouble(searchSalary.getText().trim());

                }
                if (bool[2]) {
                    matches = matches && String.valueOf(emp.getCity()).equals(searchEmail.getText());
                }
                if (bool[3]) {
                    matches = matches && String.valueOf(emp.getPhonenum()).equals(searchType.getText());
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

        tabel.setItems(paymentList);  // Reset to the original list
    }



    @FXML
    protected void delete(ActionEvent event) throws IOException {

        int a=paymentList.size();
        for(int i=a-1;i>=0;i--) {
            custamerr firstEmployee = paymentList.get(i);
            if(firstEmployee.getDelete().isSelected()) {
                try {
                    String sql="delete from customer where id="+firstEmployee.getId();
                    Connection conn = DriverManager.getConnection(url, user, password);
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.executeUpdate();
                    paymentList.remove(firstEmployee);
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null,"This Employee Cannot Be Deleted");
                }
                tabel.setItems(FXCollections.observableArrayList(paymentList));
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

