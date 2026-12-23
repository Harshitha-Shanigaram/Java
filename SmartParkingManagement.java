package com.pocProofOfConcept;

import java.util.Scanner;

public class SmartParkingManagement {

	public static void main(String[] args) {
		
		System.out.println("============================");
		System.out.println("    SMART PARKING SYSTEM    ");
		System.out.println("      (Use UPPERCASE)       ");
		System.out.println("============================");


		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Vehicle Number:");
		String vnum = sc.next();
				
		System.out.println("Enter Vehicle Type:");
		String vehicle = sc.next();
		
		if( vehicle.equals("FOUR-WHEELER")) {
			
			System.out.println("Is Parking Slot Available?:");
			boolean isAvailableSlot = sc.nextBoolean();
			
		    if(isAvailableSlot) {
		    	
		    	double hourlyRate= 50;
		    	System.out.println("HourlyRate for FOUR-Wheeler:"+hourlyRate);
		    	
		    	System.out.println("Enter Customer Type:");
		    	String customer = sc.next();
		    	
		    	if(customer.equals("REGULAR")) {
		    		
		    		System.out.println("Enter Parking Hours:");
				    int hours = sc.nextInt();
				    
				    if(hours<=0) {
				    	
				    	System.err.println("Invalid input");
				    	
					}else if( hours>12 ) {
						
						double extraFee = 100;
						
						double parkingFee = hourlyRate * hours ;
											    
					    double finalAmount = parkingFee + extraFee;
					    System.out.println("Final Amount:"+finalAmount);
					    
				    }else if( hours>=7  && hours<=12 ) {
				    	
				    	double extraFee = 50;
				    	
					    double parkingFee = hourlyRate * hours ;
					    
					    double finalAmount = parkingFee + extraFee;
					    System.out.println("Final Amount:"+finalAmount);
					    
				    }else if( hours>=4  && hours<7 ) {
				    	
				    	double extraFee = 20;
				    	
					    double parkingFee = hourlyRate * hours ;
					    
					    double finalAmount = parkingFee + extraFee;
					    System.out.println("Final Amount:"+finalAmount);
					    
				    }else if( hours>=1  && hours<4 ) {
				    	
				    	double extraFee = 0;
				    	
					    double parkingFee = hourlyRate * hours ;
					    
					    double finalAmount = parkingFee + extraFee;
					    System.out.println("Final Amount:"+finalAmount);
					    
				    }else {
				    	
				    	System.out.println("Invalid Parking Hours");
				    	
				    }
			    }else if( customer.equals("VIP")) {
			    	
			    	System.out.println("Enter Parking Hours:");
					
			    	int hours = sc.nextInt();
			    	
			    	if(hours<=0) {
			    		
						System.err.println("Invalid Parking Hours");
						
					}else if( hours>12 ) {
						
						double extraFee = 100;
						
						double parkingFee = hourlyRate * hours ;
						
						double subTotal = parkingFee + extraFee;
						
						double discount = subTotal * (10.0/100.0);
						System.out.println("VIP Discount:"+discount);
						
						double finalAmount = subTotal - discount;
						System.out.println("Final Amount:"+finalAmount);
						
					}else if( hours>=7  && hours<=12 ) {
						
						double extraFee = 50;
						
						double parkingFee = hourlyRate * hours ;
						
						double subTotal = parkingFee + extraFee;
						
						double discount = subTotal * (10.0/100.0);
						System.out.println("VIP Discount:"+discount);
						
						double finalAmount = subTotal - discount;
						System.out.println("Final Amount:"+finalAmount);
						
					}else if( hours>=4  && hours<7 ) {
						
						double extraFee = 20;
						
						double parkingFee = hourlyRate * hours ;
						
						double subTotal = parkingFee + extraFee;
						
						double discount = subTotal * (10.0/100.0);
						System.out.println("VIP Discount:"+discount);
						
						double finalAmount = subTotal - discount;
						System.out.println("Final Amount:"+finalAmount);
						
					}else if( hours>=1  && hours<4 ) {
						
						double extraFee = 0;
						
						double parkingFee = hourlyRate * hours ;
						
						double subTotal = parkingFee + extraFee;
						
						double discount = subTotal * (10.0/100.0);
						System.out.println("VIP Discount:"+discount);
						
						double finalAmount = subTotal - discount;
						System.out.println("Final Amount:"+finalAmount);
						
					}else {
						System.err.println("Invalid Parking Hours");
					}
				}else {
					System.err.println("Invalid Customer Type");
				}
			}else {
				System.err.println("Parking is Full");
			}
		}else if( vehicle.equals("TWO-WHEELER")) {
			
			System.out.println("Is Parking Slot Available?:");
			boolean isAvailableSlot = sc.nextBoolean();
			
		    if(isAvailableSlot) {
		    	
		    	double hourlyRate= 20;
		    	System.out.println("HourlyRate for TWO-Wheeler:"+hourlyRate);
		    	
		    	System.out.println("Enter Customer Type:");
		    	String customer = sc.next();
		    	
		    	if(customer.equals("REGULAR")) {
		    		
		    		System.out.println("Enter Parking Hours:");
				    int hours = sc.nextInt();
				    
				    if(hours<=0) {
				    	
				    	System.err.println("Invalid Parking Hours");
				    	
					}else if( hours>12 ) {
						
						double extraFee = 100;
						
					    double parkingFee = hourlyRate * hours ;
					    
					    double finalAmount = parkingFee + extraFee;
					    System.out.println("Final Amount:"+finalAmount);
					    
				    }else if( hours>=7  && hours<=12 ) {
				    	
				    	double extraFee = 50;
				    	
					    double parkingFee = hourlyRate * hours ;
					    
					    double finalAmount = parkingFee + extraFee;
					    System.out.println("Final Amount:"+finalAmount);
					    
				    }else if( hours>=4  && hours<7 ) {
				    	
				    	double extraFee = 20;
				    	
					    double parkingFee = hourlyRate * hours ;
					    
					    double finalAmount = parkingFee + extraFee;
					    System.out.println("Final Amount:"+finalAmount);
					    
				    }else if( hours>=1  && hours<4 ) {
				    	
				    	double extraFee = 0;
				    	
					    double parkingFee = hourlyRate * hours ;
					    
					    double finalAmount = parkingFee + extraFee;
					    System.out.println("Final Amount:"+finalAmount);
					    
				    }else {
				    	
				    	System.err.println("Invalid Parking Hours");
				    	
				    }
			    }else if( customer.equals("VIP")) {
			    	
			    	System.out.println("Enter Parking Hours:");
					
			    	int hours = sc.nextInt();
			    	
			    	if(hours<=0) {
			    		
						System.err.println("Invalid Parking Hours");
						
					}else if( hours>12 ) {
						
						double extraFee = 100;
						
						double parkingFee = hourlyRate * hours ;
						
						double subTotal = parkingFee + extraFee;
						
						double discount = subTotal * (10.0/100.0);
						System.out.println("VIP Discount:"+discount);
						
						double finalAmount = subTotal - discount;
						System.out.println("Final Amount:"+finalAmount);
						
					}else if( hours>=7  && hours<=12 ) {
						
						double extraFee = 50;
						
						double parkingFee = hourlyRate * hours ;
						
						double subTotal = parkingFee + extraFee;
						
						double discount = subTotal * (10.0/100.0);
						System.out.println("VIP Discount:"+discount);
						
						double finalAmount = subTotal - discount;
						System.out.println("Final Amount:"+finalAmount);
						
					}else if( hours>=4  && hours<7 ) {
						
						double extraFee = 20;
						
						double parkingFee = hourlyRate * hours ;
						
						double subTotal = parkingFee + extraFee;
						
						double discount = subTotal * (10.0/100.0);
						System.out.println("VIP Discount:"+discount);
						
						double finalAmount = subTotal - discount;
						System.out.println("Final Amount:"+finalAmount);
						
					}else if( hours>=1  && hours<4 ) {
						
						double extraFee = 0;
						
						double parkingFee = hourlyRate * hours ;
						
						double subTotal = parkingFee + extraFee;
						
						double discount = subTotal * (10.0/100.0);
						System.out.println("VIP Discount:"+discount);
						
						double finalAmount = subTotal - discount;
						System.out.println("Final Amount:"+finalAmount);
						
					}else {
						System.err.println("Invalid Parking Hours");
					}
				}else {
					System.err.println("Invalid Customer Type");
				}
			}else {
				System.err.println("Parking is Full");
			}
		}else {
			System.err.println("Invalid Vehicle Type");
		}
		sc.close();
	}
}
