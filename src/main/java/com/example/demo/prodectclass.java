package com.example.demo;

import com.jfoenix.controls.JFXCheckBox;
import javafx.application.Application;
import javafx.scene.control.TableView;

public class prodectclass  {
    private int id;
    private String name;
    private String supplirname;
    private String entrydate;
    private int amount;
    private String werehouse;
    private double sellingprice;
    private String section;
    private TableView<prodectclass> tabel;

    public prodectclass( int id, String name, String supplirname, String entrydate, int amount, String werehouse, double sellingprice, String section, TableView<prodectclass> tabel) {
        this.id = id;
        this.name = name;
        this.supplirname = supplirname;
        this.entrydate = entrydate;
        this.amount = amount;
        this.werehouse = werehouse;
        this.sellingprice = sellingprice;
        this.section = section;
        this.tabel = tabel;
    }



    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSupplirname() {
        return supplirname;
    }

    public String getEntrydate() {
        return entrydate;
    }

    public int getAmount() {
        return amount;
    }

    public String getWerehouse() {
        return werehouse;
    }



    public double getSellingprice() {
        return sellingprice;
    }

    public String getSection() {
        return section;
    }
}
