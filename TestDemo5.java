package com.javaintro;

public class TestDemo5 {

	public static void main(String[] args) {
    System.out.println("Main method started!");
    welcome();
	}

	static void welcome(){
		System.out.println("Static block1!");
		hello();
		TestDemo5 t = new TestDemo5();
		t.vcube();
		t.hyd();
	}
	
	void vcube() {
	System.out.println("instance block1!");
	}
	
	static void hello(){
		System.out.println("static block2!");
		
	}
	
	void hyd() {
		System.out.println("instance block2!");
	}
}
