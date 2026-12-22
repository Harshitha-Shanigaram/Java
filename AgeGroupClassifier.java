package com.elseif;

import java.util.Scanner;

public class AgeGroupClassifier {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age:");
		int age = sc.nextInt();
		
		if( age>0 && age>=60 ) {
			System.out.println("You are a senior Citizen");
		}else if( age>=21 && age<=59) {
			System.out.println("You are Adult");
		}else if(age>=15 && age<20){
			System.out.println("You are a Teenager");
		}else if(age>0 && age<15){
			System.out.println("You are a kid");
		}else {
			System.out.println("Invalid Age");
		}
		
		sc.close();
	}

}
