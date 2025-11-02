package com.example.demo;
import com.jfoenix.controls.JFXCheckBox;
import javafx.scene.control.TableView;

public class paymentlist {
    private JFXCheckBox ch;
    private int id; //**
    private String Vmethod; //*
    private String date; //*
    private double amount; //*
    private String cusname;
    private String empname;
    private int customerid; //*
    private int employeeid; //*
    private TableView<paymentlist> tabel;
    public paymentlist(JFXCheckBox a, int idd, double amountt, String Vmethodd, String datee,String cusnamee,String empnamee, int customeridd, int employeeidd, TableView<paymentlist> tabell) {
        ch = a;
        id = idd;
        amount = amountt;
        Vmethod = Vmethodd;
        date = datee;
        cusname = cusnamee;
        empname = empnamee;
        customerid = customeridd;
        employeeid = employeeidd;
        tabel = tabell;


    }

    public JFXCheckBox getDelete() {
        return ch;
    }


    public int getId() {
        return id;
    }

    public String getVmethod() {
        return Vmethod;
    }

    public String getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    public String getCusname() {
        return cusname;
    }

    public String getEmpname() {
        return empname;
    }

    public int getCustomerid() {
        return customerid;
    }

    public int getEmployeeid() {
        return employeeid;
    }


}
