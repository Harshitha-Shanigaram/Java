package com.elseif;

import java.util.Scanner;

public class VehicleRentalCalculator {

	public static void main(String[] args) {
		
		System.out.println("Available Vechiles are:");
		System.out.println("bike");
		System.out.println("car");
		System.out.println("jeep");
		System.out.println("bus");
		System.out.println("------------------------------");
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Vechile Type:");
		String vechile = sc.next();
		
		if ( vechile.equals("bike") ){
			
			System.out.println("Enter Rental Days:");
			int days = sc.nextInt();
			
			if(days>0) {
				double dailyRental = 500;
				double totalAmount = days * dailyRental;
				System.out.println("Total Amount:"+totalAmount);
			}else {
				System.out.println("Invalid days");
			}
		}else if (vechile.equals("car")) {
			
			System.out.println("Enter Rental Days:");
			int days = sc.nextInt();
			
			if(days>0) {
				double dailyRental = 1500;
				double totalAmount = days * dailyRental;
				System.out.println("Total Amount:"+totalAmount);
			}else {
				System.out.println("Invalid days");
			}
		}else if(vechile.equals("jeep")) {
			
			System.out.println("Enter Rental Days:");
			int days = sc.nextInt();
			
			if(days>0) {
				double dailyRental = 3500;
				double totalAmount = days * dailyRental;
				System.out.println("Total Amount:"+totalAmount);
			}else {
				System.out.println("Invalid days");
			}
		}else if(vechile.equals("bus")) {
			
			System.out.println("Enter Rental Days:");
			int days = sc.nextInt();
			
			if(days>0) {
				double dailyRental = 6000;
				double totalAmount = days * dailyRental;
				System.out.println("Total Amount:"+totalAmount);
			}else {
				System.out.println("Invalid days");
			}
		}else {
			System.out.println("Invalid Vechile");
		}
		
		sc.close();
	}

}
