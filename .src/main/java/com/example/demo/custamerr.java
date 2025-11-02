package com.example.demo;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import javafx.collections.FXCollections;
import javafx.scene.control.TableView;

import java.io.IOException;

public class custamerr{
    private JFXCheckBox ch;
    private int id;
    private String name;
    private int phonenum;
    private String city;
    private String street;
    private double dept;
    private TableView<custamerr> tabel;
    public custamerr(JFXCheckBox a,int idd, String namee, int phonenumm, String cityy, String streett, double deptt, TableView<custamerr> tabell) {
        ch=a;
        id = idd;
        name = namee;
        phonenum=phonenumm;
        city=cityy;
        street=streett;
        dept=deptt;
        this.tabel = tabell;

    }
    public JFXCheckBox getDelete() {
        return ch;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPhonenum() {
        return phonenum;
    }

    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    public double getDept() {
        return dept;
    }


}
