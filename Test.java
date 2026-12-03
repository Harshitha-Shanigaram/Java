package com.javaintro;

class Island_of_Isolation {
	Island_of_Isolation reference;
}

public class Test {

	public static void main(String[] args) {
		Island_of_Isolation i1 = new Island_of_Isolation();
	    Island_of_Isolation i2 = new Island_of_Isolation();
	    
	    i1.reference = i2;
	    i2.reference = i1;
	    
	    i1 = null;
	    i2 = null;
	    
	    System.gc();
	    System.out.println("GC Called!!");
	    System.out.println("i1 :"+i1);
	    System.out.println("i2 :"+i2);
	    //System.out.println("i1.reference :"+i1.reference);  ---here it get Nullpointerexception  error
	   // System.out.println("i2.reference :"+i2.reference);  ---here it get Nullpointerexception  error
	    
	}

}