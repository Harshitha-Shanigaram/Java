package com.elseif;

import java.util.Scanner;

public class OnlineShoppingDeliveryChecker {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Delivery distance in kilometres:");
		int distance = sc.nextInt();
		
		if(distance<=0) {
			System.out.println("Invalid Distance");
		}else if( distance>30) {
			System.err.println("Delivery Unavailable");
		}else if( distance>20 && distance<=30) {
			double deliveryfee = 120;
			System.out.println("Delivery Fee:"+deliveryfee);
		}else if( distance>10 && distance<=20) {
			double deliveryfee = 80;
			System.out.println("Delivery Fee:"+deliveryfee);
		}else if( distance>=5 && distance<=10) {
			double deliveryfee = 50;
			System.out.println("Delivery Fee:"+deliveryfee);
		}else {
			double deliveryfee = 30;
			System.out.println("Delivery Fee:"+deliveryfee);		
		}
		
		sc.close();
	}

}
