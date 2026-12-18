package com.operators;

public class BitwiseOperators1 {

	public static void main(String[] args) {

		int a = 10;
		int b = 5;
		int c = 3;
		
		int d = a++ + ++b * c-- - --a + b++ * ++c - a-- + --b * c++;
		
		System.out.println(d);
	}

}
