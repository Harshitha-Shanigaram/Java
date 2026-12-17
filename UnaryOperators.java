package com.operators;

public class UnaryOperators {

	
	// Unary operators +, - ,++, --
	public static void main(String[] args) {

		int a = 10;
		int b= 35;
		
		System.out.println(a++);
		System.out.println(++a);
		System.out.println(a--);
		System.out.println(--a);
		System.out.println(b++);
		System.out.println(++b);
		System.out.println(b--);
		System.out.println(--b);
		
		System.out.println("a:"+a);
		System.out.println("b:"+b);
		
		System.out.println(a++ + b-- + --a - ++b + ++a - b++ + a-- - ++b);

		
	}

	
}
