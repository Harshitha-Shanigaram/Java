package com.javafundamentals;

public class Test5 {

	static int total_amount = 100;
	static int price_of_pencil = 7;
	   
	public static void main(String[] args) {
		div();
		mul();
		mod();
    
	}

	static void div() {
		int a = total_amount/price_of_pencil;
		System.out.println("No.of pencils purchased :"+ a);
	}
	
	static void mod() {
		int b = total_amount%price_of_pencil;
		System.out.println("Remaining amount :"+ b );

	}
	static void mul() {
		int a = total_amount/price_of_pencil;
		int b = price_of_pencil;
		System.out.println("Money spent :" + a * b);
	}
}
