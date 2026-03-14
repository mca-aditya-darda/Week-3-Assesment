package com.capgemini.java_hibernate_task_24.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.*;

@Entity
@Table(name="orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String customerName;

    private LocalDate orderDate;

    @OneToMany(mappedBy="order", cascade=CascadeType.ALL)
    private List<Dish> dishes = new ArrayList<>();

    public Order(){}

    public Order(String customerName, LocalDate orderDate){
        this.customerName = customerName;
        this.orderDate = orderDate;
    }

    public int getId(){
        return id;
    }

    public String getCustomerName(){
        return customerName;
    }

    public LocalDate getOrderDate(){
        return orderDate;
    }

    public List<Dish> getDishes(){
        return dishes;
    }

    public void addDish(Dish d){
        dishes.add(d);
        d.setOrder(this);
    }
}