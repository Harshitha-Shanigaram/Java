package com.operators;

public class SwappingBitwise {

	int a =10;
	int b= 30;

	
	public  void main(String[] args) {

		
		System.out.println("Before Swapping");
		
		System.out.println("A:"+a);
		System.out.println("B:"+b);
		
		System.out.println("After Swapping");
		a = a^b;		
		b = a^b;
		System.out.println("A:"+(a+b));
 		System.out.println("B:"+(a-b));

	}

}
