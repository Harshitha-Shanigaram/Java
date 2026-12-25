package com.logicalAndConditionalStatements;

import java.util.Scanner;

public class ATMWithdrawalAmount {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Balance:");
		double balance = sc.nextDouble();
		
		System.out.println("Enter Withdraw Amount:");
		double amount = sc.nextDouble();
		
		if( amount < balance ) {
			System.out.println("You can withdraw");
		}else {
			System.out.println("Insufficient Balance");
		}
		
		sc.close();
	}

}
