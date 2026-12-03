package com.javafundamentals; 

public class Test {   
	
	
	
	public static void main(String[] args) { 
		String s = "harshitha_65$";
		
		if (s.matches("[a-zA-Z_$][a-zA-Z0-9_$]*")) {
			
			System.out.println("Valid Identifier ");
			
        }

		else {
			System.out.println("Invalid Identifier ");

		}
	}

}
