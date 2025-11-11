package com.example.autorennenfx;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;


public class Fahrzeug {
    private double x;
    private double y;
    private int laenge;
    private Color color;
    protected double geschwindigkeit;
    protected double maxGeschwindigkeit;
    private double beschleunigung;
    private double bremsweg;

    public Fahrzeug(int y,Color farbe,int laenge,double maxGeschwindigkeit,double beschleunigung,double bremsweg){

    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Point2D getPoint() {
        return null;//?
    }
}
