package com.operators;


// Also called compound operators
public class AssignmentOperators {
	
	int a = 10;

	public  void main(String[] args) {

// int cannot convert to double
//		a = a +2.5;
		
		a += 5;                // a = a + 5
		System.out.println(a);
		
		a -= 5;               // a = a - 5
		System.out.println(a);

		a *= 15;               // a = a * 15
		System.out.println(a);

		a /= 20;               // a = a /20
		System.out.println(a);
		
		a %= 5;               // a = a % 20
		System.out.println(a);


	}

}
