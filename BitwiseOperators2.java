package com.operators;

public class BitwiseOperators2 {

	public static void main(String[] args) {

		int a = 20;
		int b = 8;
		int c = 3;
		
		int d = ((a*a++) + ++b * c-- - (--a*a) + (b++ ^ ++c) - (a*a--) + --b * c++);
		
		System.out.println(d);
	}

}
