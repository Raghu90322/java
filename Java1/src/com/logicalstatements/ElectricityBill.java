package com.logicalstatements;

import java.util.Scanner;

public class ElectricityBill {
	static String bt;
	static double ut;
	static double total;

	static Scanner sc = new Scanner(System.in);

	static void main() {
		System.out.println("Enetr The Bill Type: ");
		bt = sc.next();
		System.out.println("Enter Units: ");
		ut = sc.nextDouble();
	}

	public static void main(String[] args) {

		main();
		display();

		switch (bt) {
		case "Domestic" -> {
			total = ut * 5;

		}
		case "Commercial" -> {
			total = ut * 8;

		}
		case "Industrial" -> {
			total = ut * 10;

		}
		}

	}

	static void display() {
		System.out.println("----Electricity Bill----");
		System.out.println("Electricity: " + bt);
		System.out.println("Units: " + ut);
		System.out.println("Total Amount: " + total);

	}
}
