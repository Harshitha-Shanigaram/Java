package com.operators;

public class BitwiseOperators {

	
	// Bitwise operators & | ^ ~
	public static void main(String[] args) {

		System.out.println("------ Bitwise & Operator -------");
		System.out.println(true & true);
		System.out.println(true & false);
		System.out.println(false & true);
		System.out.println(false & false);
		
		System.out.println(123 & 31);
		System.out.println(79 & 53);
		System.out.println(45 & 18);
		
		
		System.out.println("------ Bitwise | Operator -------");
		System.out.println(true | true);
		System.out.println(true | false);
		System.out.println(false | true);
		System.out.println(false | false);
		
		System.out.println(123 | 31);
		System.out.println(85 | 15);
		System.out.println(45 | 18);
		System.out.println(79 | 53);


		System.out.println("------ Bitwise ^ Operator -------");
		System.out.println(true ^ true);
		System.out.println(true ^ false);
		System.out.println(false ^ true);
		System.out.println(false ^ false);
		
		System.out.println(123 ^ 31);
		System.out.println(85 ^ 15);
		System.out.println(45 ^ 18);
		System.out.println(79 ^ 53);
		
		System.out.println("------ Bitwise ~ Operator -------");
		System.out.println( ~ 10); // formula -(n-1) output is 11

	}

}
