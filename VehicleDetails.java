package com.javafundamentals;

import java.util.Scanner;

public class VehicleDetails {
	
	String num;
	String brand;
	String model;
	String fuel;
	double price;

	void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
	
	VehicleDetails v = new VehicleDetails();
	
	System.out.println("Enter your vechile no :");
	v.num = sc.nextLine();
	
	System.out.println("Enter your vechile brand :");
	v.brand = sc.nextLine();
	
	System.out.println("Enter your vechile model :");
	v.model = sc.nextLine();
	
	sc.nextLine();
	System.out.println("Enter your vechile fuel type :");
	v.fuel = sc.nextLine();
	
	System.out.println("Enter your vechile price :");
	v.price = sc.nextDouble();
	
	System.out.println("--------------- Vechile Details -----------------");
	
	System.out.println("Vechile Number :"+v.getVechileNumber());
	
	System.out.println("Vechile Brand :"+v.getVechileBrand());
	
	System.out.println("Vechile Model :"+v.getVechileModel());

	System.out.println("Vechile Fuel Type :"+v.getFuelType());

	System.out.println("Vechile Price :"+v.getPrice());

	

	}

	String getVechileNumber() {
		return num;
	}
	
	String getVechileBrand() {
		return brand;
	}
	
	String getVechileModel() {
		return model;
	}
	
	String getFuelType() {
		return fuel;
	}
	
	double getPrice() {
		return price;
	}
}
