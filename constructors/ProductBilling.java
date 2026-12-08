package com.constructors;

public class ProductBilling {
	
	String prdtname;
	double price;
	int qnty;

	ProductBilling(){
		System.out.println("No-arg Constructor called!");
	}
	
	ProductBilling(String prdtname,double price,int qnty){
		System.out.println("Parameterized Constructor called!!");
		this.prdtname = prdtname;
		this.price = price;
		this.qnty= qnty;
	}
	public static void main(String[] args) {
		
		System.out.println("main methos started!!");
		
		ProductBilling p = new ProductBilling();
		p.display();
		
		p.prdtname = "Laptop";
		p.price = 54000;
		p.qnty = 3 ; 
		p.display();
		
		ProductBilling p1 = new ProductBilling("IPhone",180000,5);
		p1.display();

		System.out.println("main method ended!!");
	}

	void display() {
		System.out.println("Product Name  :"+prdtname);
		System.out.println("Product Price :"+price);
		System.out.println("Quantity      :"+qnty);
		System.out.println("Total Price   :"+qnty*price);
		System.out.println("----------------------------");
	}
}
