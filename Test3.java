package com.javafundamentals;

public class Test3 {
	
	static int a = 10;
	static int b = 8;
	
	static  void add(){
		
		System.out.println(a + b);
		sub();

	}
	
	static void sub() {
	
		System.out.println(a - b);
		mul();
	}
	
	static void mul() {
		
		System.out.println(a * b);
		div();
	}
	
    static void div() {
		
		System.out.println(a / b);
		mod();
	}
    
    static void mod() {
		
		System.out.println(a % b);
	}

	public static void main(String[] args) {
    add();
	}

}
