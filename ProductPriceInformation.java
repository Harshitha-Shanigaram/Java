package com.javafundamentals;

public class ProductPriceInformation {

	void main(String[] args) {

	System.out.println("----------------Product Price Information--------------");
	
	System.out.println("Product Name :"+productName());
	
	System.out.println("Product Brand :"+productBrand());
	
	System.out.println("Fixed Price :"+fixedPrice());
	
	System.out.println("Discount :"+discount());
	
	System.out.println("Final Price :"+finalPrice());
	}
	
	String productName() {
		return "Laptop";
	}
	
	String productBrand() {
		return "HP";
	}
	
	double fixedPrice() {
		return 60000;
	}
	
	float discount() {
		return (float) 12.5;
	}

    double finalPrice() {
    	return (fixedPrice()*discount()/10);
    }
}
