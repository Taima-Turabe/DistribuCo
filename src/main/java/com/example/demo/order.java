package com.example.demo;
//import net.sf.jasperreports.engine.*;
//import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
//import net.sf.jasperreports.engine.design.JRDesignQuery;
//import net.sf.jasperreports.engine.design.JasperDesign;
//import net.sf.jasperreports.engine.xml.JRXmlLoader;
//import net.sf.jasperreports.view.JRViewer;
//import net.sf.jasperreports.view.JasperViewer;

import java.io.*;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import javax.swing.*;
import javax.xml.crypto.Data;
import java.net.URL;
import java.sql.*;
import java.util.HashMap;
import java.util.ResourceBundle;
import javafx.scene.Node;

public class order implements Initializable {
    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    @FXML
    ObservableList<orderr> paymentList = FXCollections.observableArrayList();
    @FXML
    public javafx.scene.control.TableColumn<orderr, JFXCheckBox> delet;
    @FXML
    public TableView<orderr> tabel;
    @FXML
    public javafx.scene.control.TableColumn<orderr, Integer> id;
    @FXML
    public javafx.scene.control.TableColumn<orderr, String> nameemp;
    @FXML
    public javafx.scene.control.TableColumn<orderr, String> namecus;
    @FXML
    public javafx.scene.control.TableColumn<orderr, String> date;
    @FXML
    public javafx.scene.control.TableColumn<orderr, Double> total;
    @FXML
    public javafx.scene.control.TableColumn<orderr, Double> profit;
    @FXML
    public javafx.scene.control.TableColumn<orderr, Integer> idemp;
    @FXML
    public javafx.scene.control.TableColumn<orderr, Integer> idcus;
    @FXML
    public javafx.scene.control.TableColumn<orderr, String> status;
    @FXML
    public JFXButton sea;
    @FXML
    public TextField ser;
    @FXML
    public Label ser1;

    @FXML
    public void initialize(URL location, ResourceBundle resources) {

        delet.setCellValueFactory(new PropertyValueFactory<orderr, JFXCheckBox>("delete"));
        id.setCellValueFactory(new PropertyValueFactory<orderr, Integer>("id"));
        nameemp.setCellValueFactory(new PropertyValueFactory<orderr, String>("nameemp"));
        namecus.setCellValueFactory(new PropertyValueFactory<orderr, String>("namecus"));
        date.setCellValueFactory(new PropertyValueFactory<orderr, String>("date"));
        total.setCellValueFactory(new PropertyValueFactory<orderr, Double>("total"));
        if(logg.myclass.namer.equals("admin")) {
            profit.setCellValueFactory(new PropertyValueFactory<orderr, Double>("profit"));
        }
        idemp.setCellValueFactory(new PropertyValueFactory<orderr, Integer>("idemp"));
        idcus.setCellValueFactory(new PropertyValueFactory<orderr, Integer>("idcus"));
        status.setCellValueFactory(new PropertyValueFactory<orderr, String>("status"));
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            ResultSet rs;
            if(logg.myclass.namer=="admin") {
                String sql = "select * from public.order";
                rs = stmt.executeQuery(sql);
            }
            else{
                String sql = "select * from public.order where employeeid = "+UserSession.getSignInId();
                rs = stmt.executeQuery(sql);
            }



            while(rs.next()){
                Statement stmt1 = conn.createStatement();
                String sql1 = "SELECT first_name, second_name, therd_name FROM public.employee WHERE id = " + rs.getInt("employeeid");
                ResultSet rs1 = stmt1.executeQuery(sql1);
                Statement stmt2 = conn.createStatement();

                String sql2 = "SELECT firstname, secondname, therdname FROM public.customer WHERE id = " + rs.getInt("customerid");
                ResultSet rs2 = stmt2.executeQuery(sql2);
                String namecus = "";
                String nameemp = "";
                if (rs2.next()) {
                      namecus = rs2.getString("firstname") + " " + rs2.getString("secondname") + " " + rs2.getString("therdname");
                }
                if (rs1.next()) {
                    nameemp = rs1.getString("first_name") + " " + rs1.getString("second_name") + " " + rs1.getString("therd_name");
                }
                paymentList.add(new orderr(new JFXCheckBox(),rs.getInt("id"), nameemp, namecus, rs.getString("date"), rs.getDouble("totalprice"),rs.getDouble("profit"), rs.getInt("employeeid"),rs.getInt("customerid"),rs.getString("status"),tabel));
                tabel.setItems(paymentList);
            }
             //JasperDesign jasperDesign= JRXmlLoader.load();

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
            ResultSet rs;
            if(logg.myclass.namer.equals("admin")) {
                String sql = "select * from public.order";
                rs = stmt.executeQuery(sql);
            }
            else{
                String sql = "select * from public.order where employeeid = "+UserSession.getSignInId();
                rs = stmt.executeQuery(sql);
            }
            while (rs.next()) {
                Statement stmt1 = conn.createStatement();
                String sql1 = "SELECT first_name, second_name, therd_name FROM public.employee WHERE id = " + rs.getInt("employeeid");
                ResultSet rs1 = stmt1.executeQuery(sql1);
                Statement stmt2 = conn.createStatement();

                String sql2 = "SELECT firstname, secondname, therdname FROM public.customer WHERE id = " + rs.getInt("customerid");
                ResultSet rs2 = stmt2.executeQuery(sql2);
                String namecus = "";
                String nameemp = "";
                if (rs2.next()) {
                    namecus = rs2.getString("firstname") + " " + rs2.getString("secondname") + " " + rs2.getString("therdname");
                }
                if (rs1.next()) {
                    nameemp = rs1.getString("first_name") + " " + rs1.getString("second_name") + " " + rs1.getString("therd_name");
                }
                paymentList.add(new orderr(new JFXCheckBox(),rs.getInt("id"), nameemp, namecus, rs.getString("date"), rs.getDouble("totalprice"),rs.getDouble("profit"), rs.getInt("employeeid"),rs.getInt("customerid"),rs.getString("status"),tabel));
                tabel.setItems(paymentList);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void add( ActionEvent event) throws IOException{
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("adddetails.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            addOrder serch = loader.getController();
            serch.setMainController(this);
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("searchorder.fxml"));
            Parent root = loader.load();
            filterorder serch = loader.getController();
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
   /* public void prient( ActionEvent event) throws IOException{
        try {
            // تحميل ملف JRXML
            JasperDesign jasperDesign;
            JasperReport jasperReport;
            JasperPrint jasperPrint;
            OutputStream output;
            InputStream input;
            //File file = new File("C:\\Users\\DELL\\IdeaProjects\\demo\\src\\main\\resources\\report\\Blank_A4_1.jrxml"); // ضع هنا المسار إلى ملف JRXML
            input=new FileInputStream(new File("C:\\Users\\DELL\\IdeaProjects\\demo\\src\\main\\resources\\report\\Blank_A4_1.jrxml"));
            Connection con = DriverManager.getConnection(url, user, password);
            jasperDesign=JRXmlLoader.load(input);
            JRDesignQuery des=new JRDesignQuery();
            jasperReport=JasperCompileManager.compileReport(jasperDesign);
            jasperPrint=JasperFillManager.fillReport(jasperReport, null, con);
            output= new FileOutputStream(new File("EmployeeReport.pdf"));
            JasperExportManager.exportReportToPdfStream(jasperPrint,output);
            JFrame frame = new JFrame("Report");
            frame.getContentPane().add(new JRViewer(jasperPrint));
            frame.pack();
            frame.setVisible(true);
        } catch (JRException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }*/

    @FXML
    private HBox box ;
    @FXML
    private HBox boxp ;
    @FXML
    private TextField idemplyee = new TextField();
    @FXML
    private TextField idcustamer = new TextField();
    @FXML
    private TextField datee= new TextField();
    @FXML
    private TextField totall= new TextField();
    @FXML
    private Label sal;

    boolean bool[]={false,false,false,false};

    @FXML
    protected void nameFilter() throws IOException {
        Label newLabel = new Label("IDEmployee ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        idemplyee.getStyleClass().add("text-fiel");
        box.getChildren().addAll(newLabel, idemplyee);
        bool[0]=true;
    }

    @FXML
    protected void amountFilter() throws IOException {
        Label newLabel = new Label("  IDCustamer ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        idcustamer.getStyleClass().add("text-fiel");
        box.getChildren().addAll(newLabel, idcustamer);
        bool[1]=true;
    }
    protected void emailFilter() throws IOException {
        Label newLabel = new Label(" Date ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        datee.getStyleClass().add("text-fiel");
        boxp.getChildren().addAll(newLabel, datee);
        bool[2]=true;
    }
    protected void typeFilter() throws IOException {
        Label newLabel = new Label("  Total ");
        newLabel.getStyleClass().add("llabel");
        newLabel.setFont(Font.font("Arial", 15));
        totall.getStyleClass().add("text-fiel");
        boxp.getChildren().addAll(newLabel, totall);
        bool[3]=true;
    }
    protected void clearHbox() throws IOException {
        box.getChildren().clear();
        boxp.getChildren().clear();
    }


    @FXML
    private void searchFilter() {
        ObservableList<orderr> filteredList = FXCollections.observableArrayList();
        boolean f= true;
        sal.setVisible(false);
        if (!idcus.getText().matches("\\d+") && bool[1]==true ) {
            f =false;
            sal.setVisible(true);
        }
        if (f) {

            for (orderr emp : paymentList) {
                boolean matches = true;

                if (bool[0]) {
                    matches = matches && emp.getIdemp()==(Integer.parseInt(idemplyee.getText().trim()));
                }
                if (bool[1]) {
                    matches = matches && emp.getIdcus()==(Integer.parseInt(idcus.getText().trim()));
                }
                if (bool[2]) {
                    matches = matches && emp.getDate().equals(date.getText());
                }
                if (bool[3]) {
                    matches = matches && emp.getTotal().equals(Double.parseDouble(totall.getText()));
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
        idemplyee.clear();
        idcustamer.clear();
        datee.clear();
        totall.clear();

        tabel.setItems(paymentList);
    }
    public class numorder {
        public static int num;
    }
    @FXML
    protected void searchdet(ActionEvent event) throws IOException, SQLException {
        boolean bol =true;
        if (ser.getText() == null || !(ser.getText().matches("\\d+"))) {
            ser1.setVisible(true);
            bol = false;
        }
        if(bol) {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt2 = conn.createStatement();
            ResultSet rs1;
            if(logg.myclass.namer.equals("admin")) {
                String sql = "SELECT COUNT(*) FROM \"order\" WHERE id = " + Integer.parseInt(ser.getText());
                rs1 = stmt2.executeQuery(sql);
            }
            else{
                String sql = "SELECT COUNT(*) FROM \"order\" WHERE id = " + Integer.parseInt(ser.getText()) + " AND employeeid = " + UserSession.getSignInId();

                rs1 = stmt2.executeQuery(sql);
            }


            if (rs1.next()) {
                if (rs1.getInt(1) == 0) {
                    ser1.setVisible(true);
                    bol = false;
                }
            }
        }
        if(bol){
            numorder.num=Integer.parseInt(ser.getText());
            FXMLLoader loader = new FXMLLoader(getClass().getResource("serchorderdatils.fxml"));
            Parent secondRoot = loader.load();
            Stage newWindow = new Stage();
            newWindow.setTitle("Order Details"); // يمكنك تخصيص عنوان النافذة
            newWindow.setScene(new Scene(secondRoot));
            newWindow.show();

        }

    }

    @FXML
    protected void delete(ActionEvent event) throws IOException, SQLException {
        int a=paymentList.size();
        for(int i=a-1;i>=0;i--) {
            orderr firstorder = paymentList.get(i);

            if(firstorder.getDelete().isSelected()) {
                try {
                    String sql1="select * from \"orderdetails\" where orderid="+firstorder.getId();
                    Connection conn = DriverManager.getConnection(url, user, password);
                    PreparedStatement pstm = conn.prepareStatement(sql1);
                    ResultSet as= pstm.executeQuery();
                    while(as.next()) {
                        String sql4 = "UPDATE public.goods SET amount = amount + ? WHERE id = ?";
                        PreparedStatement stmt4 = conn.prepareStatement(sql4);
                        stmt4.setInt(1, as.getInt("amount"));
                        stmt4.setInt(2, as.getInt("prodectid"));
                        stmt4.executeUpdate();
                    }
                    String sql5 = "DELETE FROM \"orderdetails\" WHERE orderid = " + firstorder.getId();
                    Statement stmt2 = conn.createStatement();
                    stmt2.executeUpdate(sql5);
                    String sql="delete from \"order\" where id="+firstorder.getId();
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.executeUpdate();
                    Statement stmt4 = conn.createStatement();
                    String sql4 = "UPDATE public.customer SET dept = dept - "+firstorder.getTotal() +" WHERE id = "+firstorder.getIdcus();
                    stmt4.executeUpdate(sql4);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                paymentList.remove(firstorder);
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

