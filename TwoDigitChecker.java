package com.logicalAndConditionalStatements;

import java.util.Scanner;

public class TwoDigitChecker {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int number = sc.nextInt();
		
		if((number>=10 && number<=99) ||(number>=-10 && number<=-99)) {
			System.out.println(number + " is Two digit number");
		}else {
			System.out.println(number + " is Not Two digit number");
		}
		
		sc.close();
	}

}
