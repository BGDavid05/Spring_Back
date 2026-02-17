package edu.bbte.idde.bdim2323.model;

import java.time.LocalDate;

public class UsedCar {
    private Long id;
    private String title;
    private String brand;
    private int year;
    private double price;
    private int kilometers;
    private LocalDate uploadDate;

    public UsedCar() {
    }

    public UsedCar(Long id, String title, String brand, int year, double price, int kilometers, LocalDate uploadDate) {
        this.id = id;
        this.title = title;
        this.brand = brand;
        this.year = year;
        this.price = price;
        this.kilometers = kilometers;
        this.uploadDate = uploadDate;
    }

    //Gettrers
    public Long getId() {
        return id;
    }

    public int getKilometers() {
        return kilometers;
    }

    public LocalDate getUploadDate() {
        return uploadDate;
    }

    public double getPrice() {
        return price;
    }

    public int getYear() {
        return year;
    }

    public String getTitle() {
        return title;
    }

    public String getBrand() {
        return brand;
    }

    //Setters
    public void setUploadDate(LocalDate uploadDate) {
        this.uploadDate = uploadDate;
    }

    public void setKilometers(int mileage) {
        this.kilometers = mileage;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
