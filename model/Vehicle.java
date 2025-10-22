package com.codegnan.model;

public class Vehicle {
   private int id;
   private String name;
   private String type;
   private String color;
   private double price;
   public Vehicle() {
	super();
	// TODO Auto-generated constructor stub
   }
   public Vehicle(int id, String name, String type, String color, double price) {
	super();
	this.id = id;
	this.name = name;
	this.type = type;
	this.color = color;
	this.price = price;
   }
   public int getId() {
	return id;
   }
   public void setId(int id) {
	this.id = id;
   }
   public String getName() {
	return name;
   }
   public void setName(String name) {
	this.name = name;
   }
   public String getType() {
	return type;
   }
   public void setType(String type) {
	this.type = type;
   }
   public String getColor() {
	return color;
   }
   public void setColor(String color) {
	this.color = color;
   }
   public double getPrice() {
	return price;
   }
   public void setPrice(double price) {
	this.price = price;
   }
   @Override
   public String toString() {
	return "Vehicle [id=" + id + ", name=" + name + ", type=" + type + ", color=" + color + ", price=" + price + "]";
   }
}
