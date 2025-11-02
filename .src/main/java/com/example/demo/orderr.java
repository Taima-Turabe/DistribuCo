package com.example.demo;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import javafx.collections.FXCollections;
import javafx.scene.control.TableView;

import java.io.IOException;

public class orderr{
    private JFXCheckBox ch;
    private int id;
    private String nameemp;
    private String  namecus;
    private String date;
    private Double total;
    private double profit;
    private int idemp;
    private int idcus;
    private String status;
    private TableView<orderr> tabel;
    public orderr(JFXCheckBox a,int idd, String namee, String hiree, String sal, Double phonenumm,Double profit, int emaill, int pass, String typee, TableView<orderr> tabell) {
        ch=a;
        id = idd;
        nameemp = namee;
        namecus = hiree;
        date =sal;
        total=phonenumm;
        idemp=emaill;
        idcus=pass;
        status=typee;
        this.profit=profit;
        this.tabel = tabell;

    }
    public JFXCheckBox getDelete() {
        return ch;
    }


    public int getId() {
        return id;
    }

    public String getNameemp() {
        return nameemp;
    }

    public String getNamecus() {
        return namecus;
    }

    public String getDate() {
        return date;
    }

    public Double getTotal() {
        return total;
    }
    public Double getProfit() {
        return profit;
    }

    public int getIdemp() {
        return idemp;
    }

    public int getIdcus() {
        return idcus;
    }

    public String getStatus() {
        return status;
    }


}
