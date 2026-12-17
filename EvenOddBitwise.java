package com.operators;

import java.util.Scanner;

public class EvenOddBitwise {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter x:");
		int x = sc.nextInt();
		
		if((x&1)==0) {
			System.out.println("The given number is Even");
		}else {
			System.out.println("The given number is Odd");
		}
		
	}

}

