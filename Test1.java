package com.javaintro;

public class Test1 {
	
	
	 {
		System.out.println("instance block1!");
		
	 }
	 

	public static void main(String[] args) {
            System.out.println("main method started!");
            Test1 t1 = new Test1();
            Test1 t2 = new Test1();
            Test1 t3 = new Test1();
            System.out.println("main method ended!");
	}
	
	 {
		System.out.println("instance block2!");
	 }
	
     {
		System.out.println("instance block3!");
	 }

}
