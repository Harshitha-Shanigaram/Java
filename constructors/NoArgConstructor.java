package com.constructors;

public class NoArgConstructor {

	public static void main(String[] args) {
		System.out.println("main method called!");
		
		NoArgConstructor n = new NoArgConstructor();	
		
		System.out.println("main method ended!!");
	}

	NoArgConstructor(){
    	System.out.println("No-Arg Constructor Called! ");
    }
}
