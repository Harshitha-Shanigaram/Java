package com.javaintro;

public class TestDemo1 {
	
	
	// Static Block
	 static int x ;
	
	// instance block
	{
		x ++;
	}
	
	public static void main(String[] args) {
		TestDemo1 a = new TestDemo1();
	    TestDemo1 b = new TestDemo1();
	    TestDemo1 c = new TestDemo1();
        System.out.println("No.of created objects are " + x);
     
	}
    
}
