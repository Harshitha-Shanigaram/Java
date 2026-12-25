package com.logicalAndConditionalStatements;

import java.util.Scanner;

public class GamingTournamentEntry {

	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Game level:");
		int level = sc.nextInt();
		
		System.out.println("Are you Registered?:");
		boolean isregister = sc.nextBoolean();
		
		if( level>100 && isregister) {
			System.out.println("Welcome to the Tournament!!");
		}else {
			System.out.println("No Entry");
			System.out.println("Better Luck Next Time!!");
		}
		
		sc.close();
	}

}
