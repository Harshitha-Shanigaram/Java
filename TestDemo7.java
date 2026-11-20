package com.javaintro;

public class TestDemo7 {
	
	

		String Name;
		int Roll_No;
		int Batch;
		String Mobile_No;
		String College_Name;
	
	static void welcome() {
		 TestDemo7 t = new TestDemo7();
		 TestDemo7 t1 = new TestDemo7();
		
		t.Name = "Harshitha";
		t.Roll_No = 12156;
		t.Batch = 81;
		t.Mobile_No = "9876543210";
		t.College_Name = "Vcube";
		
		
		t1.Name = "Sahithya";
		t1.Roll_No = 12189;
		t1.Batch = 81;
		t1.Mobile_No = "6485138548";
		t1.College_Name = "Vcube";
		
		t.hello();
		t1.hello();
		
	}
	
	void hello() {
		System.out.println("Name :"+Name);
		System.out.println("Roll_No :"+Roll_No);
		System.out.println("Batch :"+Batch);
		System.out.println("Mobile_No :"+Mobile_No);
		System.out.println("College_Name :"+College_Name);
		
		
	}

	public static void main(String[] args) {
		System.out.println("main method called!!");
		
		welcome();
		
		System.out.println("main method ended!!");
	}

}
