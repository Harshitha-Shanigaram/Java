package com.javaintro;

public class HelloWorld {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("Welcome to Java");
		Class.forName("java.lang.System");	
		Class.forName("java.lang.System.Out");	
		Class.forName("com.javaintro.Welcome");
		Class.forName("com.mysql.cj.jdbc.Driver");
	}
}
