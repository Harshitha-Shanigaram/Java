package com.elseif;

import java.util.Scanner;

public class InsurancePremiumCalculator {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Age:");
		int age = sc.nextInt();
		
		if( age<=0 ) {
			System.out.println("Invalid Age");
		}else if( age>=60 ) {
			System.out.println("Eligible for Insurance Premium");
			System.out.println("You Won 12000/- Insurance Premium");
		}else if( age>=40 && age<60) {
			System.out.println("Eligible for Insurance Premium");
			System.out.println("You Won 9000/- Insurance Premium");
		}else if( age>=26 && age<40) {
			System.out.println("Eligible for Insurance Premium");
			System.out.println("You Won 7000/- Insurance Premium");
		}else if( age>=18 && age<=26) {
			System.out.println("Eligible for Insurance Premium");
			System.out.println("You Won 5000/- Insurance Premium");
		}else {
			System.out.println("Not Eligible for Insurance Premium");
		}
		
		
		sc.close();
		
	}

}
