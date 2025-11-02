package com.example.demo;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import javafx.collections.FXCollections;
import javafx.scene.control.TableView;

import java.io.IOException;

public class emplyeee{
    private JFXCheckBox ch;
    private int id;
    private String name;
    private String hire;
    private int salary;
    private int phonenum;
    private String email;
    private String passward;
    private String type;
    private TableView<emplyeee> tabel;
    public emplyeee(JFXCheckBox a,int idd, String namee, String hiree, int sal, int phonenumm, String emaill, String pass, String typee, TableView<emplyeee> tabell) {
        ch=a;
        id = idd;
        name = namee;
         hire = hiree;
        salary =sal;
        phonenum=phonenumm;
        email=emaill;
         passward=pass;
         type=typee;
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

    public String getHire() {
        return hire;
    }

    public int getSalary() {
        return salary;
    }

    public int getPhonenum() {
        return phonenum;
    }

    public String getEmail() {
        return email;
    }

    public String getPassward() {
        return passward;
    }

    public String getType() {
        return type;
    }


}
