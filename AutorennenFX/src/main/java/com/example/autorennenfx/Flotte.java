package com.example.autorennenfx;

import javafx.geometry.Point2D;

import java.util.ArrayList;

public class Flotte {
    private ArrayList<Fahrzeug> fahrzeug;

    public Flotte(){

    }

    public ArrayList<Fahrzeug> getFahrzeug() {
        return fahrzeug;
    }

    public int getAnzahl(){
        return 1; //?
    }

    public Point2D getPoint(int i){
        return new Point2D(0,0); //?
    }

    public void beschleunigung(int i){

    }

    public void bremsen(int i){

    }

    public void hupen(int i){

    }
}
