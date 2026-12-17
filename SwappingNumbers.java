package com.operators;

public class SwappingNumbers {
	
	int a = 10;
	int b = 20;

	public  void main(String[] args) {
		
		System.out.println("Before Swapping :");
		System.out.println("a:"+a);
		System.out.println("b:"+b);
		
        int c = a+b;
		
		System.out.println("After Swapping without using temp:");
		System.out.println("a :"+(c-a));
		System.out.println("b :"+(c-b));
		
		
		int temp = 0;
		temp = a;
		int a = b;
		
		System.out.println("After Swapping :");
		System.out.println("a :" +a);
		System.out.println("b :"+temp);

	}
	

}
