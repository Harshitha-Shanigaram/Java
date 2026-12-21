package com.logicalAndConditionalStatements;

import java.util.Scanner;

public class UppercaseLowercase {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

	    System.out.println("Enter a character:");
	    char character = sc.next().charAt(0);

	    boolean isAlphabet = false;
	    
	    if(character >= 'A' && character <= 'Z') {
	    	isAlphabet = true;
	    	System.out.println("It is an Uppercase");
	    }else {
	    	isAlphabet = false;
	    }

	    
	    if(character >= 'a' && character <= 'z') {
	    	isAlphabet = true;
	    	System.out.println("It is an Lowercase");
	    }else {
	    	
	    }

	    
	    if(isAlphabet) {
	    	System.out.println("It is  an Alphabet");
	    }else {
	    	System.out.println("It is Not an Alphabet");
	    }
	    
	    sc.close();
	    
	}

}
