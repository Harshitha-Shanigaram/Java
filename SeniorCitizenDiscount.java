package com.logicalAndConditionalStatements;

import java.util.Scanner;

public class SeniorCitizenDiscount {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age:");
		int age = sc.nextInt();
		
		if(age>=60) {
			System.out.println("Eligible for Senior Citizen Discount");
		}else {
			System.out.println("Not Eligible for Senior Citizen Discount");
		}
		
		sc.close();
	}

}
