package com.logicalAndConditionalStatements;

import java.util.Scanner;

public class GreaterofTwoNumbers {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two number1:");
		int number1 = sc.nextInt();
		
		System.out.println("Enter two number2:");
		int number2 = sc.nextInt();
		
		if(number1>number2) {
			System.out.println(number1+" is Greater");
		}else {
			System.out.println(number2+" is Greater");
		}
		
		sc.close();
	}

}
