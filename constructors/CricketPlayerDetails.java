package com.constructors;

public class CricketPlayerDetails {
	
	String playername;
	String country;
	int matches;
	int runs;
	
	CricketPlayerDetails(){
		System.out.println("No-arg constructor called!");
	}
	
	CricketPlayerDetails(String playername,String country,int matches,int runs){
		System.out.println("Parameterized constructor called!!");
		this.playername = playername;
		this.country = country;
		this.matches = matches;
		this.runs = runs;
	}
	

	void display() {
		System.out.println("Player Name    :"+playername);
		System.out.println("Country        :"+country);
		System.out.println("Runs           :"+runs);
		System.out.println("Matches Played :"+matches);
		System.out.println("Batting Average:"+(float) runs/matches);
		System.out.println("-----------------------------------");

	}
	public static void main(String[] args) {
		System.out.println("main method started!");
		
		CricketPlayerDetails c = new CricketPlayerDetails();
		c.display();

		c.playername = "MS Dhoni";
		c.country = "India";
		c.matches = 5;
		c.runs = 450;
		c.display();
		
		CricketPlayerDetails c1 = new CricketPlayerDetails("Virat Kohli","India",5,300);
		c1.display();

		System.out.println("main method ended!!");
	}

}
