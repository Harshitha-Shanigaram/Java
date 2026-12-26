package com.switchcases;

import java.util.Scanner;

public class TrafficLights {

	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);
		String yn = "";
		
		do {
			
		System.out.println("Enter a Color:");
		String color = sc.next();
		
		switch(color) {
		case "RED" -> {
			System.out.println("STOP");
		}
		case "GREEN" -> {
			System.out.println("GO");
		}
		case "YELLOW" -> {
			System.out.println("READY TO GO");
		}
		
		default -> System.err.println("INVALID COLOR");
		}
		
		System.out.println("Do you want to continue?:");
        yn = sc.next();
		
		}while(yn.equalsIgnoreCase("Y"));
		sc.close();
	}

}
