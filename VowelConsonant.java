package com.logicalAndConditionalStatements;

import java.util.Scanner;

public class VowelConsonant {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a character:");
		char character = sc.next().charAt(0);
		
		boolean isAlphabet = false;
		boolean isVowel =  false;
		
		
		if((character >= 'A' && character <= 'Z') ||(character >= 'a' && character <= 'z')) {
			isAlphabet = true;
		}else {
			isAlphabet = false;
		}
		
		
		if((character == 'a' || character == 'e' || character == 'i' || character == 'o' || character == 'u' || 
				character == 'A' || character == 'E' || character == 'I' || character == 'O' || character == 'U' )) {
			isVowel =  true;
		}else {
			isVowel =  false;
		}
		
		if (isAlphabet && isVowel) {
			System.out.println("It is an Vowel");
		} 
		if (isAlphabet && !isVowel) {
			System.out.println("It is a Consonant");
		} 
		
		if(!isAlphabet) {
			System.out.println("it is Not an Alphabet");
		  }

         sc.close();
	}

}
