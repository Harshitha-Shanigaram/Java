package com.javafundamentals;

import java.util.Scanner;

//With Return type + With Parameters

public class FindingAreas {

	void main(String[] args) {

		
	Scanner sc = new Scanner(System.in);
	
	System.out.println("----------------------- Areas ------------------------ ");

	
	System.out.println("Enter Radius Value:");
	double radius = sc.nextDouble();
	
	System.out.println("Area of Circle :"+getAreaOfCircle((int) radius));
	
	System.out.println("-------------------- ");

	
	System.out.println("Enter Length Value:");
	float length = sc.nextFloat();
	System.out.println("Enter Breadth Value:");
	float breadth = sc.nextFloat();
	
	System.out.println("Area of Rectangle :"+getAreaOfRectangle(length,breadth));
	
	System.out.println("-------------------- ");

	
	System.out.println("Enter Side Value :");
	float side = sc.nextFloat();
	
	System.out.println("Area of Square :"+getAreaOfSquare(side));

	
	System.out.println("-------------------- ");

	System.out.println("Enter Base Value :");
	float base = sc.nextFloat();
	System.out.println("Enter Height Value :");
	float height = sc.nextFloat();
		
	System.out.println("Area of Triangle :"+getAreaOfTriangle(base,height));
	
	System.out.println("-------------------- ");

	}
	
	double getAreaOfCircle(int radius) {
		return Math.PI*radius*radius;
	}
	
	double getAreaOfRectangle(float length,float breadth) {
		return length*breadth;
	}
	
	double getAreaOfSquare(float side) {
		return side*side;
	}
	
	double getAreaOfTriangle(float base,float height) {
		return 0.5*base*height;
	}
}
