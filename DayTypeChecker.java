package com.elseif;

import java.util.Scanner;

public class DayTypeChecker {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Day:");
		int day = sc.nextInt();
		
		if(day<=0 || day>7) {
			System.out.println("Invalid day");
		}
		else if( day>0 && day <=5 ) {
			System.out.println("Weekday");
		}else {
			System.out.println("Weekend");
		}
		
		sc.close();
	}

}
