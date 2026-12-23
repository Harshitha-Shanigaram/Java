package com.switchcases;

import java.util.Scanner;

public class StatusCodes {

	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Status code:");
		int statusCode = sc.nextInt();
		
		switch(statusCode) {
		
		case 200 ->System.out.println("Ok");
		case 201 ->System.out.println("Created");
		case 202 ->System.out.println("Forbidden");
		case 404 ->System.out.println("Not Found");
		}
		
		sc.close();
	
	}

}
