package com.constructors;

public class ParameterizedConstructor {
	
	int id;
	String name;

	public static void main(String[] args) {
		
		System.out.println("main method started!!");
		
		ParameterizedConstructor p = new ParameterizedConstructor(101,"Sindhu");
		
		p.info();
		
		System.out.println("main method ended!!");
	}

	ParameterizedConstructor(int id,String name){
		this.id = id;
		this.name = name;
		System.out.println("Parameterized Constructor called!!");
	}
	
	void info() {
		System.out.println("Student ID :"+id);
		System.out.println("Student Name :"+name);
	}
}
