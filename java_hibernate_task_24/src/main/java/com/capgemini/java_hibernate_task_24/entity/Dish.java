package com.capgemini.java_hibernate_task_24.entity;

import jakarta.persistence.*;

@Entity
public class Dish {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String dishName;
    private int quantity;
    private double price;

    @ManyToOne
    @JoinColumn(name="order_id")
    private Order order;

    public Dish(){}

    public Dish(String dishName,int quantity,double price){
        this.dishName=dishName;
        this.quantity=quantity;
        this.price=price;
    }

    public int getId(){
        return id;
    }

    public String getDishName(){
        return dishName;
    }

    public int getQuantity(){
        return quantity;
    }

    public double getPrice(){
        return price;
    }

    public void setQuantity(int quantity){
        this.quantity=quantity;
    }

    public void setOrder(Order order){
        this.order=order;
    }
}