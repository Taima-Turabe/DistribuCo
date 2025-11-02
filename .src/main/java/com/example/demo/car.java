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

public class car implements Initializable {
    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    @FXML
    ObservableList<carr> carList = FXCollections.observableArrayList();
    @FXML
    public javafx.scene.control.TableColumn<carr, JFXCheckBox> delet;
    @FXML
    public TableView<carr> tabel;
    @FXML
    public javafx.scene.control.TableColumn<carr, Integer> numcar;
    @FXML
    public javafx.scene.control.TableColumn<carr, String> model;
    @FXML
    public javafx.scene.control.TableColumn<carr,Integer> lic;
    @FXML
    public javafx.scene.control.TableColumn<carr, Integer> licdate;
    @FXML
    public javafx.scene.control.TableColumn<carr, String> nameemp;
    @FXML
    public javafx.scene.control.TableColumn<carr, Integer> idemp;

    @FXML
    public JFXButton sea;

    @FXML
    public void initialize(URL location, ResourceBundle resources) {
        delet.setCellValueFactory(new PropertyValueFactory<carr, JFXCheckBox>("delete"));
        numcar.setCellValueFactory(new PropertyValueFactory<carr, Integer>("numcar"));
        model.setCellValueFactory(new PropertyValueFactory<carr, String>("model"));
        lic.setCellValueFactory(new PropertyValueFactory<carr, Integer>("lic"));
        licdate.setCellValueFactory(new PropertyValueFactory<carr, Integer>("licdate"));
        nameemp.setCellValueFactory(new PropertyValueFactory<carr, String>("nameemp"));
        idemp.setCellValueFactory(new PropertyValueFactory<carr, Integer>("idemp"));

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            String sql = "select * from public.cars";
            PreparedStatement stmt1 = conn.prepareStatement(sql);
            ResultSet rs = stmt1.executeQuery();

            while (rs.next()) {
                Statement stmt2 = conn.createStatement();
                String sqll = "select first_name, second_name, therd_name from public.employee where id=" + rs.getInt("id_empoyee");
                ResultSet rss = stmt2.executeQuery(sqll);

                if (rss.next()) {
                    String name = rss.getString("first_name") + " " + rss.getString("second_name") + " " + rss.getString("therd_name");
                    carList.add(new carr(new JFXCheckBox(), rs.getInt("num_car"), rs.getString("model"), rs.getInt("license"), rs.getString("license_date"), name, rs.getInt("id_empoyee"), tabel));
                }

                rss.close();
                stmt2.close();
            }

            rs.close();
            stmt1.close();

            tabel.setItems(carList);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }



 public void refreshTable() {
        carList.clear();
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt2 = conn.createStatement();
            String sql = "select * from public.cars";
            ResultSet rs = stmt2.executeQuery(sql);
            while (rs.next()) {
                String sqll = "select first_name,second_name,therd_name from public.employee where id=" + rs.getInt("id_empoyee");
                Statement stmt8 = conn.createStatement();
                ResultSet rss = stmt8.executeQuery(sqll);
                if (rss.next()) {
                    String name = rss.getString("first_name") + " " + rss.getString("second_name") + " " + rss.getString("therd_name");
                    carList.add(new carr(new JFXCheckBox(), rs.getInt("num_car"), rs.getString("model"), rs.getInt("license"), rs.getString("license_date"), name, rs.getInt("id_empoyee"), tabel));
                    tabel.setItems(carList);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


   public void add( ActionEvent event) throws IOException{
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("addcar.fxml"));
            Parent root = loader.load();
            addcar serch = loader.getController();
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("editcar.fxml"));
            Parent root = loader.load();
            editcar serch = loader.getController();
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

    public void filterAction( ActionEvent event) throws IOException {
        sea.setDisable(true);
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("filtercar.fxml"));
            Parent root = loader.load();
            filtercar serch = loader.getController();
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
    private Label sal;

    boolean bool[]={false,false,false,false};

    @FXML

    protected void nameFilter() throws IOException {
        Label newLabel = new Label(" Num car ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchName.getStyleClass().add("text-fiel");
        box.getChildren().addAll(newLabel, searchName);
        bool[0]=true;
    }

    @FXML

    protected void amountFilter() throws IOException {
        Label newLabel = new Label("  model ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchSalary.getStyleClass().add("text-fiel");
        box.getChildren().addAll(newLabel, searchSalary);
        bool[1]=true;
    }
    protected void emailFilter() throws IOException {
        Label newLabel = new Label(" ID employee");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        searchEmail.getStyleClass().add("text-fiel");
        boxp.getChildren().addAll(newLabel, searchEmail);
        bool[2]=true;
    }
    protected void clearHbox() throws IOException {
        box.getChildren().clear();
        boxp.getChildren().clear();
    }


    @FXML
    private void searchFilter() {
        ObservableList<carr> filteredList = FXCollections.observableArrayList();
        boolean f= true;
        sal.setVisible(false);


        if (f) {

            for (carr emp : carList) {
                boolean matches = true;

                if (bool[0]) {
                    matches = matches && emp.getNumcar()==(Integer.parseInt(searchName.getText().trim()));
                }
                if (bool[1]) {
                    matches = matches && String.valueOf(emp.getModel()).equals(searchSalary.getText().trim());
                }
                if (bool[2]) {
                    matches = matches && emp.getIdemp()==(Integer.parseInt(searchEmail.getText()));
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

        tabel.setItems(carList);  // Reset to the original list
    }



    @FXML
    protected void delete(ActionEvent event) throws IOException {

        int a=carList.size();
        for(int i=a-1;i>=0;i--) {
            carr firstEmployee = carList.get(i);
            if(firstEmployee.getDelete().isSelected()) {
                try {
                    String sql="delete from cars where num_car="+firstEmployee.getNumcar();
                    Connection conn = DriverManager.getConnection(url, user, password);
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.executeUpdate();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                carList.remove(firstEmployee);
                tabel.setItems(FXCollections.observableArrayList(carList));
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

