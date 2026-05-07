package com.packages;

import java.time.LocalDateTime;

public class Product {
	private int id;
    private String name;
    private int quantity;
    private double price;
    private LocalDateTime createdAt;

    public Product(int id, String name, int quantity, double price, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.createdAt = createdAt;
    }

    public int getId() { 
    	return id; 
    	}
    public String getName() { 
    	return name;
    	}
    public int getQuantity() { 
    	return quantity; 
    	}
    public double getPrice() { 
    	return price;
    	}
    public LocalDateTime getCreatedAt() {
    	return createdAt;
    	}

    public void display() {
        System.out.println(id + " | " + name + " | " +
                quantity + " | " + price + " | " + createdAt);
    }
}
