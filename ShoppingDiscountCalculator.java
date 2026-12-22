package com.elseif;

import java.util.Scanner;

public class ShoppingDiscountCalculator {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Purchase Amount:");
		double amount = sc.nextDouble();
		
		if( amount<=0) {
			System.out.println("Invalid Amount");
		}else if( amount>= 20000) {
			int discountPercentage = 20;
			System.out.println("Discount Percentage:"+discountPercentage);
			double discount = amount * (discountPercentage / 100.0);
			System.out.println("Discount:"+discount);
			double finalAmount = amount - discount;
			System.out.println("Final Amount:"+finalAmount);
		}else if( amount>=10000 && amount<20000){
			int discountPercentage = 15;
			System.out.println("Discount Percentage:"+discountPercentage);
			double discount = amount * (discountPercentage / 100.0);
			System.out.println("Discount:"+discount);
			double finalAmount = amount - discount;
			System.out.println("Final Amount:"+finalAmount);
		}else if( amount>=5000 && amount<10000) {
			int discountPercentage = 10;
			System.out.println("Discount Percentage:"+discountPercentage);
			double discount = amount * (discountPercentage / 100.0);
			System.out.println("Discount:"+discount);
			double finalAmount = amount - discount;
			System.out.println("Final Amount:"+finalAmount);
		}else if( amount>=1000 && amount<5000) {
			int discountPercentage = 5;
			System.out.println("Discount Percentage:"+discountPercentage);
			double discount = amount * (discountPercentage / 100.0);
			System.out.println("Discount:"+discount);
			double finalAmount = amount - discount;
			System.out.println("Final Amount:"+finalAmount);
		}else {
			int discountPercentage = 0;
			System.out.println("Discount Percentage:"+discountPercentage);
			System.out.println("Final Amount:"+amount);
		}
		
		sc.close();
		
	}

}
