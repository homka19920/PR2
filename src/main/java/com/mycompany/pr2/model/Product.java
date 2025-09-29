/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr2.model;

/**
 *
 * @author STUDENT 1
 */
public class Product {
    private String name;       
    private String category;   
    private int price;         

    
    public Product(String name, String category, int price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

   
    public String getPrice() {
        int rubles = price / 100;
        int kopecks = price % 100;
        return String.format("%d.%02d", rubles, kopecks);
    }

    @Override
    public String toString() {
        return String.format("Product(Name: %s, Category: %s, Price: %s)", name, category, getPrice());
    }

   
    public static void main(String[] args) {
        Product product = new Product("Laptop", "Electronics", 10250); 
        System.out.println(product);
    }
}
