package com.javafundamentals;

import java.math.*;

public class Test4 {

	public static void main(String[] args) {
    
     BigInteger a1 = new BigInteger("100");
     BigInteger a2 = new BigInteger("200");

     
     BigDecimal d1 = new BigDecimal("10");
     BigDecimal d2 = new BigDecimal("12");

     System.out.println("Using BigIntergers");
     System.out.println(a1.add(a2));
     System.out.println(a2.subtract(a1));
     System.out.println(a1.multiply(a2));
     System.out.println(a2.divide(a1));
     System.out.println();

     System.out.println("Using BigDecimals");
     System.out.println(d1.add(d2));
     System.out.println(d2.subtract(d1));
     System.out.println(d1.multiply(d2));
     System.out.println(d2.divide(d1));
     
	}

}
