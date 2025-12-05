package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;
    private int year;

    private String color;
    private String registerNumber;
    private Double price;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    @JsonBackReference
    private Owner owner;

    public Car() {}

    // Старый конструктор (оставляем)
    public Car(String brand, String model, int year, Owner owner) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.owner = owner;
    }

    // Новый конструктор — нужен для DTO с color, registerNumber и price
    public Car(String brand, String model, int year,
               String color, String registerNumber, Double price,
               Owner owner) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.registerNumber = registerNumber;
        this.price = price;
        this.owner = owner;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getRegisterNumber() { return registerNumber; }
    public void setRegisterNumber(String registerNumber) { this.registerNumber = registerNumber; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Owner getOwner() { return owner; }
    public void setOwner(Owner owner) { this.owner = owner; }
}
