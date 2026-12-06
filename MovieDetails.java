package com.javafundamentals;

import java.util.Scanner;

public class MovieDetails {
	
	String name;
	String heroname;
	String directorname;
	double ticketprice;
	String lang;

	 void main(String[] args) {
		 
	 MovieDetails m = new MovieDetails();
    
	 Scanner sc = new Scanner(System.in);
	 
	 System.out.println("Enter movie Name :");
	 m.name = sc.nextLine();
	 
	 System.out.println("Enter hero Name :");
	 m.heroname = sc.nextLine();
	 
	 System.out.println("Enter director Name :");
	 m.directorname = sc.nextLine();
	 
	 System.out.println("Enter Ticket Price :");
	 m.ticketprice = sc.nextDouble();
	 
	 sc.nextLine();
	 System.out.println("Enter movie Language :");
	 m.lang = sc.nextLine();
	 
	 System.out.println("---------------Movie Details--------------");
		
	 System.out.println("Movie Name :"+m.getMovieName());
	 
	 System.out.println("Hero Name :"+m.heroName());
	 
	 System.out.println("Director Name :"+m.directorName());
	 
	 System.out.println("Ticket Price :"+m.ticketPrice());
	 
	 System.out.println("Language :"+m.language());
	
	}
	
	String getMovieName() {
		return name;
	}
	
	String heroName() {
		return heroname;
	}
	
	String directorName() {
		return directorname;
	}
	
	double ticketPrice() {
		return ticketprice;
	}
	
	String language() {
		return lang;
	}
	
}
