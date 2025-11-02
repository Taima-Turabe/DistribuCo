package com.example.demo;

import com.jfoenix.controls.JFXCheckBox;
import javafx.scene.control.TableView;

public class shakt  {

    private int id; //**
    private int voucherid;//*
    private String bank; //*
    private String date; //
    private String status; //*
    private TableView<shakt> tabel = new TableView<>();
    public shakt( int idd ,String bankk, String datee, int voucheridd, String  Statuss, TableView<shakt> tabell) {
        id= idd;
        bank = bankk;
        date = datee;
        voucherid = voucheridd;
        date = datee;
        status = Statuss;
        tabel = tabell;


    }


    public int getId() {
        return id;
    }

    public String getBank() {
        return bank;
    }

    public String getDate() {
        return date;
    }

    public int getVoucherid() {
        return voucherid;
    }

    public String getStatus() {
        return status;
    }

}
