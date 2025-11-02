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

public class filteremp {
    @FXML
    private emloyee emp;

    public void setFirstController(emloyee emloyee) {
        emp=emloyee;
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
       /* public void initialize() {

            aa.setOnAction(event -> {
                if (aa.isSelected()) {
                    try {
                        emp.onHello();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    System.out.println("Checkbox A is not selected");
                }
            });

            bb.setOnAction(event -> {
                if (bb.isSelected()) {
                    try {
                        emp.onHello();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    System.out.println("Checkbox B is not selected");
                }
            });

            cc.setOnAction(event -> {
                if (cc.isSelected()) {
                    try {
                        emp.onHell();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    System.out.println("Checkbox C is not selected");
                }
            });
*/


    }

