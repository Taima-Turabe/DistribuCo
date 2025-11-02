package com.example.demo;
import com.jfoenix.controls.JFXCheckBox;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.stage.Stage;

import java.io.IOException;

public class filterproemp {
    @FXML
    private prodectemp emp;

    public void setFirstController(prodectemp prodect) {
        emp=prodect;
    }




    @FXML
    private JFXCheckBox aa;
    @FXML
    private JFXCheckBox bb;
    @FXML
    private JFXCheckBox cc;
    @FXML
    private JFXCheckBox dd;



    @FXML
    public void select( ActionEvent event) throws IOException{
        emp.sea.setDisable(false);
        emp.clearHbox();
        emp.bool[0]=false;
        emp.bool[1]=false;
        emp.bool[2]=false;
        emp.bool[3]=false;

        if (aa.isSelected()) {
            try {
                emp.nameFilter();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        if (bb.isSelected()) {
            try {
                emp.amountFilter();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        if (cc.isSelected()) {
            try {
                emp.emailFilter();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        if (dd.isSelected()) {
            try {
                emp.typeFilter();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();

    }


}

