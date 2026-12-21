package com.logicalAndConditionalStatements;

import java.util.Scanner;

public class ProfitLoss {
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Selling Price:");
		double SellingPrice  = sc.nextDouble();
		
		System.out.println("Enter Cost Price:");
		double CostPrice  = sc.nextDouble();
		
		if(SellingPrice>CostPrice ) {
			
			System.out.println("Profit :"+ (SellingPrice - CostPrice));
			
		}else {
			
		System.out.println("Loss:"+ (CostPrice - SellingPrice));
		
		}
		
		sc.close();
		
	}

}
