package com.logicalAndConditionalStatements;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter input:");
		int input = sc.nextInt();
		
		if(input%2==0) 
			System.out.println("Even");
		else 
			System.out.println("Odd");
		
		sc.close();
		
	}

}
