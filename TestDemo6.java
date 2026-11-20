package com.javaintro;

public class TestDemo6 {
	
	
	void hello() {
		System.out.println("Anonymous object called!");
		// out of scope
		TestDemo6 t = new TestDemo6();
		}
	
	@Override
	protected void finalize() throws Throwable {            //finalize method called by System.gc() method
	      System.out.println("finalize method called!!");

	}
	
	public static void main(String[] args) {
      System.out.println("main method started!");
      TestDemo6 e1 = new TestDemo6();
      TestDemo6 e2 = new TestDemo6();
      TestDemo6 e3 = new TestDemo6();
      
      System.out.println("main method ended!");

      
      // nullifying the object
      e1 = null;
      
      //Re-assinging the object
      e3=e2;
            
      //Anonymous object
      new TestDemo6().hello();
      
      System.out.println(e1);
  	  System.out.println(e2);
  	  System.out.println(e3);
  	  
      
      System.gc();            // System.gc() method called manually by user
 
	}
}
