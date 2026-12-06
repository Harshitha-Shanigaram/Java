package com.javafundamentals;

public class Calculator {
	
	void main(String[] args) {
		

	System.out.println("------------- Operations ------------");
	
	System.out.println("Addition :"+add(34,98));
	
	System.out.println("Subtraction :"+sub(60,43));
	
	System.out.println("Multipliccation :"+mul(50,67));
	
	System.out.println("Division :"+div(40,25));
	
	System.out.println("Modulus :"+mod(60,35));

	}
	
	int add(int a,int b) {
		return a+b;
	}

	
	int sub(int a,int b) {
		return a-b;
	}
	
	int mul(int a,int b) {
		return a*b;
	}
	
	float div(int a,int b) {
		return a/b;
	}
	
	float mod(int a,int b) {
		return a%b;
	}
}
