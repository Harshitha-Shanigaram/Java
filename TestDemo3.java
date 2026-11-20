package com.javaintro;

public class TestDemo3 {

	public static void main(String[] args) {
    System.out.println("Main method started!");
    TestDemo3 t = new TestDemo3();
    welcome();
    hello();
    t.vcube();
    t.hyd();
	}

	static void welcome(){
		System.out.println("Static block1!");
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
