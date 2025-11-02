package com.example.demo;
import com.jfoenix.controls.JFXCheckBox;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableView;

public class detailsList {
    private JFXCheckBox checkBox;
    private int id; //**
    private double totalprice;//*
    private int amount; //*
    private int prodectid; //*
    private TableView<detailsList> tabel;
    private  String nameprod;
    public detailsList(JFXCheckBox bb,int idd,String nameprodectdouble,Double totalpricee, int amountt, int prodectidd, TableView<detailsList> tabell) {
        checkBox=bb;
        id = idd;
        nameprod = nameprodectdouble;
        totalprice = totalpricee;
        amount = amountt;
        prodectid = prodectidd;
        tabel = tabell;

    }

    public CheckBox getCheck() {
        return checkBox;
    }

    public int getId() {
        return id;
    }

    public String getNamepro() {
        return nameprod;
    }

    public Double getTotalprice() {
        return totalprice;
    }



    public int getAmount() {
        return amount;
    }

    public int getProdectid() {
        return prodectid;
    }


}
