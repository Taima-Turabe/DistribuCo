package com.example.demo;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.sql.*;

public class editcar {
    String url = "jdbc:postgresql://localhost:5432/ayham";
    String user = "postgres";
    String password = "123456";
    @FXML
    private JFXTextField searchid;
    @FXML
    private JFXTextField secondname;
    @FXML
    private JFXTextField salary;
    @FXML
    private Button saveB;
    @FXML
    private JFXComboBox<String> tybe;
    public void initialize() throws  SQLException{
        ObservableList<String> items = FXCollections.observableArrayList();
        Connection conn = DriverManager.getConnection(url, user, password);
        String sqll="select id from employee";
        Statement stmt2 = conn.createStatement();
        ResultSet rss = stmt2.executeQuery(sqll);
        while(rss.next()){
            items.add(rss.getString("id"));
        }
        tybe.setItems(items);
        tybe.setValue("Select an Option");
        saveB.setDisable(true);
        searchid.setEditable(true);
        searchid.setText("");
        secondname.setText("");
        salary.setText("");
    }


    @FXML
    private Label mn;
    @FXML
    private Label sal;
    @FXML
    private Label adm;
    @FXML
    private Label id;
    @FXML
    private Label updateDone;


    @FXML
    private car mainController;
    @FXML
    public void setmainController(car emloyee) {
        mainController= emloyee;
    }

    @FXML
    public void search(ActionEvent event) {
        updateDone.setVisible(false);
        try {

            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            if(searchid.getText() != "") {
                String sql = "SELECT * FROM public.cars WHERE num_car = " + searchid.getText();
                ResultSet rs = stmt.executeQuery(sql);

                if (rs.next()) {
                    secondname.setText(rs.getString("model"));
                    salary.setText(rs.getString("license"));
                    tybe.setValue(rs.getString("id_empoyee"));
                    saveB.setDisable(false);
                    id.setVisible(false);
                    searchid.setEditable(false);
                } else {
                    id.setVisible(true);
                    searchid.setText("");
                    searchid.setEditable(true);

                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void saveEdit(ActionEvent event) throws SQLException {


        mn.setVisible(false);
        sal.setVisible(false);
        adm.setVisible(false);
        boolean f =true;


        String  secondnamee ="" ;
        if(secondname.getText() != "") {secondnamee = secondname.getText();}
        else {
            f = false;
            mn.setVisible(true);
        }



        String tybee ="";
        if(tybe.getValue() != "Select an Option") {tybee = tybe.getValue();}
        else {
            f = false;
            adm.setVisible(true);
        }
        String  salarye = salary.getText();
        if (!salarye.matches("\\d+") && salary.getText() == "" ) {
            f =false;
            sal.setVisible(true);
        }


        if(f) {
            try {
                Connection conn = DriverManager.getConnection(url, user, password);
                Statement stmt3 = conn.createStatement();

                String sqlq = "UPDATE public.cars SET " +
                        "model = '" + secondnamee + "', " +
                        "license = '" + salarye+ "', " +
                        "id_empoyee = " + tybee + " " +
                        "WHERE num_car = " + searchid.getText();

                stmt3.executeUpdate(sqlq);


                mainController.refreshTable();


            } catch (SQLException e) {
                e.printStackTrace();
            }

            initialize();
            updateDone.setVisible(true);
        }
    }

    @FXML
    public void cancel(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }


}
