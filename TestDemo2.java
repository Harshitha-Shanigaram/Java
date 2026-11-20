package com.javaintro;

public class TestDemo2 {
	static TestDemo2 t=new TestDemo2();

	//static block 
	static {
	    System.out.println("Static block1");
	    TestDemo2 a = new TestDemo2();
	}
	
	
	//instance block
	{
		System.out.println("instance block 1");

	}
	
	
	//main method
	public static void main(String[] args) {
       System.out.println("main method started!");
       System.out.println("main method ended!");
	} 

}
