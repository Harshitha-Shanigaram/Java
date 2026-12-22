package com.elseif;

import java.util.Scanner;

public class LoanInterestRateCalculator {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Loan Amount:");
		double amount = sc.nextDouble();
		
		if(amount<=0) {
			System.out.println("Invalid Loan Amount");
		}else if( amount>1000000) {
			double interestRate = 6;
			System.out.println("Interest:"+interestRate);
			double annualInterest = amount * (interestRate/100.0);
			System.out.println("Annual Interest:"+annualInterest);
		}else if( amount>=500000 && amount<=1000000) {
			double interestRate = 7;
			System.out.println("Interest:"+interestRate);
			double annualInterest = amount * (interestRate/100.0);
			System.out.println("Annual Interest:"+annualInterest);
		}else if( amount>=100000 && amount<500000) {
			double interestRate = 8;
			System.out.println("Interest:"+interestRate);
			double annualInterest = amount * (interestRate/100.0);
			System.out.println("Annual Interest:"+annualInterest);
		}else if( amount>=50000 && amount<100000) {
			double interestRate = 10;
			System.out.println("Interest:"+interestRate);
			double annualInterest = amount * (interestRate/100.0);
			System.out.println("Annual Interest:"+annualInterest);
		}else {
			double interestRate = 12;
			System.out.println("Interest:"+interestRate);
			double annualInterest = amount * (interestRate/100.0);
			System.out.println("Annual Interest:"+annualInterest);
		}
		
		sc.close();
	}

}
