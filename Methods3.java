package com.javafundamentals;

public class Methods3 {
	
	void main(String[] args) {
    
		System.out.println("-----------------Mobile Price Info---------------");
		
		System.out.println("Mobile Price :"+mobilePrice());
		
		System.out.println("Bank Balance :"+bankBalance());
		
		System.out.println("GST :"+gst());
		
		System.out.println("Discount Percentage :"+discountPercentage());
		
		System.out.println("Applying Discount :"+applyDiscount(0));
		
		System.out.println("Total Payable Price :"+totalPayablePrice(0));
		
		System.out.println("Remaining Balance :"+remainingBalance(0));

	}
	int mobilePrice() {
		return 15000;
	}																						
	
	long bankBalance() {
		return 500000L;
	}
	
	float gst() {
		return (float) (bankBalance()*18.5/100);
	}
	
    double discountPercentage() {
    	return (double) (mobilePrice()*12.5/100);
    }
    
    double applyDiscount(double a) {
    	return a = mobilePrice()-discountPercentage();
    }
    
    double totalPayablePrice(double t) {
    	return t = applyDiscount(0)+gst();
    }
    
    double remainingBalance(double r) {
    	return r = bankBalance()-totalPayablePrice(0);
    }
}
