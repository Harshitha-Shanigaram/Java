package com.switchcases;

import java.util.Scanner;

public class Days {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String yn ="";

		do {
			System.out.println("Enter Day:");
			int day = sc.nextInt();

		switch(day) {
		case 1 -> System.out.println("Monday");		
		case 2 -> System.out.println("Tuesday");
		case 3 -> System.out.println("Wednesday");
		case 4 -> System.out.println("Thursday");
		case 5 -> System.out.println("Friday");
		case 6 -> System.out.println("Saturday");
		case 7 -> System.out.println("Sunday");
		default->System.out.println("Invalid day");
		}
		
		System.out.println("Do you want to continue?:");
		yn = sc.next();
	  }
	
	  while(yn.equalsIgnoreCase("y"));
		
	  sc.close();
   }
	
}
