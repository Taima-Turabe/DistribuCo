package com.example.demo;

import com.jfoenix.controls.JFXCheckBox;
import javafx.scene.control.TableView;

public class prodectt {
    private JFXCheckBox delete;
    private int id;
    private String name;
    private String supplirname;
    private String entrydate;
    private int amount;
    private String werehouse;
    private double purchaseprice;
    private double sellingprice;
    private String section;
    private TableView<prodectt> tabel;

    public prodectt(JFXCheckBox delete, int id, String name, String supplirname, String entrydate, int amount, String werehouse, double purchaseprice, double sellingprice, String section, TableView<prodectt> tabel) {
        this.delete = delete;
        this.id = id;
        this.name = name;
        this.supplirname = supplirname;
        this.entrydate = entrydate;
        this.amount = amount;
        this.werehouse = werehouse;
        this.purchaseprice = purchaseprice;
        this.sellingprice = sellingprice;
        this.section = section;
        this.tabel = tabel;
    }


    public JFXCheckBox getDelete() {
        return delete;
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

    public double getPurchaseprice() {
        return purchaseprice;
    }

    public double getSellingprice() {
        return sellingprice;
    }

    public String getSection() {
        return section;
    }
}
