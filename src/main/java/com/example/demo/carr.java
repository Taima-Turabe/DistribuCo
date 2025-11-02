package com.example.demo;

import com.jfoenix.controls.JFXCheckBox;
import javafx.scene.control.TableView;

public class carr  {
    private JFXCheckBox ch;
    private int numcar;
    private String model;
    private int lic;
    private String licdate;
    private String nameemp;
    private int idemp;
    private TableView<carr> tabel;
    public carr(JFXCheckBox a, int numcarr, String modell, int licc, String licdatee, String firstnamee,int empp, TableView<carr> tabell) {

        ch=a;
        numcar=numcarr;
        model=modell;
        lic=licc;
        licdate=licdatee;
        nameemp=firstnamee;
        idemp=empp;
        this.tabel = tabell;
    }
    public JFXCheckBox getDelete() {
        return ch;
    }


    public int getNumcar() {
        return numcar;
    }

    public String getModel() {
        return model;
    }

    public int getLic() {
        return lic;
    }

    public String getLicdate() {
        return licdate;
    }

    public String getNameemp() {
        return nameemp;
    }
    public int getIdemp() {
        return idemp;
    }



}
