package com.example.demo;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import javafx.collections.FXCollections;
import javafx.scene.control.TableView;

import java.io.IOException;

public class orderdatilssearch {
    private String name;
    private double amount;
    private int price;
    private TableView<orderdatilssearch> tabel;
    public orderdatilssearch(String namee,Double amountt,int pricee, TableView<orderdatilssearch> tabell) {
      name=namee;
      amount=amountt;
      price=pricee;
      this.tabel = tabell;

    }



    public String getName() {
        return name;
    }
    public double getAmount() {
        return amount;
    }
    public int getPrice() {
        return price;
    }
    public TableView<orderdatilssearch> getTabel() {
        return tabel;
    }





}
