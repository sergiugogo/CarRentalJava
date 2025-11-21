package domain;

import java.io.Serializable;

public class Car implements Identifiable, Serializable {
    private String id;
    private String Brand;
    private String Model;
    private String Color;
    private int CubicCapacity;
    private int NrOfSeats;
    private double avgFuelConsumption;
    private double Price;

    public Car(String id, String Brand, String Model, String Color, int CubicCapacity, int NrOfSeats, double avgFuelConsumption, double Price) {
        this.id = id;
        this.Brand = Brand;
        this.Model = Model;
        this.Color = Color;
        this.CubicCapacity = CubicCapacity;
        this.NrOfSeats = NrOfSeats;
        this.avgFuelConsumption = avgFuelConsumption;
        this.Price = Price;
    }

    public void setBrand(String Brand) {
        this.Brand = Brand;
    }

    public void setModel(String model) {
        this.Model = model;
    }

    public void setColor(String color) {
        this.Color = color;
    }

    public void setCubicCapacity(int CubicCapacity) {
        this.CubicCapacity = CubicCapacity;
    }

    public void setNrOfSeats(int NrOfSeats) {
        this.NrOfSeats = NrOfSeats;
    }

    public void setAvgFuelConsumption(double avgFuelConsumption) {
        this.avgFuelConsumption = avgFuelConsumption;
    }

    public void setPrice(double price) {
        this.Price = price;
    }

    public String getID() {
        return this.id;
    }
    public void setID(String id) {
        this.id = id;
    }

    public String getBrand() {
        return this.Brand;
    }

    public String getModel() {
        return this.Model;
    }

    public String getColor() {
        return this.Color;
    }

    public int getCubicCapacity() {
        return this.CubicCapacity;
    }

    public int getNrOfSeats() {
        return this.NrOfSeats;
    }

    public double getAvgFuelConsumption() {
        return this.avgFuelConsumption;
    }

    public double getPrice() {
        return this.Price;
    }

    public String toString() {
        return this.getID() + " " + this.getBrand() + " " + this.getModel() + " " + this.getColor() + " " + this.getCubicCapacity() + " " + this.getNrOfSeats() + " " + this.getAvgFuelConsumption() + " " + this.getPrice();
    }
}
