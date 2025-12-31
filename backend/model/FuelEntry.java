package com.aemacademy.backend.model;

public class FuelEntry {
    private double liters;
    private double price;
    private int odometer;

    public double getLiters() { return liters; }
    public void setLiters(double liters) { this.liters = liters; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getOdometer() { return odometer; }
    public void setOdometer(int odometer) { this.odometer = odometer; }
}
