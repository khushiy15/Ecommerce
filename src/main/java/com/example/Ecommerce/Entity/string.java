package com.example.Ecommerce.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity

public class Product {

    @Id

    @GeneratedValue

    private Long
            id;

    private String
            name;

    private String
            description;

    private double price;

    private String
            imageName;

    private int stock;}

