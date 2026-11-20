package com.javaintro;

public class TestDemo4 {

	public static void main(String[] args) {
		System.out.println("Main method started!");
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
	
	static {
		welcome();
		hello();
		TestDemo4 t = new TestDemo4();
		t.vcube();
		t.hyd();
		
	}
}
