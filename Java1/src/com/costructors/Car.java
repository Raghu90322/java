package com.costructors;

class Vehicle{
	String brand;
	String model;
	
	Vehicle(){
		this("toyoto","innova");
		System.out.println("NO_ARG CONSTRUCTOR");
	}
	Vehicle(String brand,String model){
		this.brand = brand;
		this.model=model;
	}
	
}

public class Car extends Vehicle {
	String fuelType;
	double price;
	
	Car(String fuelType,double price){
		super("Hundi","Creata");
		this.fuelType=fuelType;
		this.price=price;
		
	}
	void display() {
		
		System.out.println("Car Model:"+model);
		System.out.println("Car Brand:"+ brand);
		System.out.println("Car Type:"+ fuelType);
		System.out.println("Car Price:"+ price);
	}

	public static void main(String[] args) {
		
		Car c = new Car("petrol",100000);
		System.out.println("main method started");
		c.display();
		System.out.println("main method ended");

	}

}
