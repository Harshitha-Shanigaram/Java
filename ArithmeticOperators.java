package com.operators;

public class ArithmeticOperators {

	int a = 50;
	int b = 40;
	public void main(String[] args) {

// Concatenation takes places because anything + String = String
		System.out.println("Addition :"+a+b);

		System.out.println("Addition :"+(a+b));
		
// The operator - is undefined for the argument type(s) String, int 
//		System.out.println("Subtraction :"+a-b);
		
     	System.out.println("Subtraction :"+(a-b));
		
		System.out.println("Multiplication :"+a*b);
		
		System.out.println("Division :"+a/b);
		
		System.out.println("Modulus :"+a%b);

	}

}
