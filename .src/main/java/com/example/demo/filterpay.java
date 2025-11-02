package com.example.demo;
import com.jfoenix.controls.JFXCheckBox;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;

import java.io.IOException;

public class filterpay {
    @FXML
    private payment pay;

    public void setFirstController(payment payy) {
        pay=payy;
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
        private JFXCheckBox ee;



        @FXML
        public void select( ActionEvent event) throws IOException{
            pay.sea.setDisable(false);
            pay.clearHbox();
            pay.bool[0]=false;
            pay.bool[1]=false;
            pay.bool[2]=false;
            pay.bool[3]=false;
            pay.bool[4]=false;

            if (aa.isSelected()) {
                try {
                    pay.amountFilter();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            if (bb.isSelected()) {
                try {
                    pay.cidFilter();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            if (cc.isSelected()) {
                try {
                    pay.eidFilter();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            if (dd.isSelected()) {
                try {
                    pay.MtypeFilter();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            if (ee.isSelected()) {
                try {
                    pay.dateFilter();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.close();

        }



    }

