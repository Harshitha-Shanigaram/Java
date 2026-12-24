package com.pocProofOfConcept;

import java.util.Scanner;

public class FoodMenu {


	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);
		String yn;
		
		do {
			
			System.out.println("Enter a Category:");
			String cat = sc.next();
			
			switch(cat) {
			    
			case "veg" -> {
				
				double vegTotal = 0;
				
				do {
					
					System.out.println("Enter a veg item:");
					String item = sc.next();
					
					switch(item) {
					
					case "vb" -> {
						
						double vbprice = 200;
						System.out.println("Veg Biryani:"+vbprice);
						vegTotal = vegTotal +vbprice;
					}
					
					case "pb" -> {
						double pbprice = 600;
						System.out.println("Panner Biryani:"+pbprice);
						vegTotal = vegTotal +pbprice;
					}
					
					case "pbm" -> {
						double pbmprice = 800;
						System.out.println("Panner Butter Masala Biryani:"+pbmprice);
						vegTotal = vegTotal +pbmprice;
					}
					
					case "mb" -> {
						double mbprice = 1000;
						System.out.println("Mushroom Biryani:"+mbprice);
						vegTotal = vegTotal +mbprice;
					}
					
					default -> System.out.println("Item is not available!!");
					
					}
					
					System.out.println("Do you want to continue?:");
					yn = sc.next();
				}
				
				while(yn.equalsIgnoreCase("y"));
				
				System.out.println("Veg Total:"+vegTotal);
			}
			
	       case "nonveg" -> {
				
				double nonvegTotal = 0;
				
				do {
					
					System.out.println("Enter a nonveg item:");
					String item = sc.next();
					
					switch(item) {
					
					case "cb" -> {
						
						double cbprice = 200;
						System.out.println("Chicken Biryani:"+cbprice);
						nonvegTotal = nonvegTotal +cbprice;
					}
					
					case "mtb" -> {
						double mtbprice = 600;
						System.out.println("Mutton Dum Biryani:"+mtbprice);
						nonvegTotal = nonvegTotal +mtbprice;
					}
					
					case "mb" -> {
						double mbprice = 800;
						System.out.println("Mutton Biryani:"+mbprice);
						nonvegTotal = nonvegTotal +mbprice;
					}
					
					case "cdb" -> {
						double cdbprice = 1000;
						System.out.println("Chicken Dum Biryani:"+cdbprice);
						nonvegTotal = nonvegTotal +cdbprice;
					}
					
					default -> System.out.println("Item is not available!!");
					
					}
					
					System.out.println("Do you want to continue?:");
					yn = sc.next();
				}
				
				while(yn.equalsIgnoreCase("y"));
				
				System.out.println("Non-Veg Total:"+nonvegTotal);
			}
	       
	       default -> System.out.println("Invalid Category");
		   
	   }
		
		System.out.println("Do you want to continue?:");
		yn = sc.next();
		
		
	}
		while(yn.equalsIgnoreCase("y"));
		
		sc.close();
  }

}
