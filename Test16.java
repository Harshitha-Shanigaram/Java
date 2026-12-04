package com.javafundamentals;

import java.util.Scanner;

public class Test16 {

	void main(String[] args) {

	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter your Name :");
	String p = sc.nextLine();
	
	System.out.println("Enter your Age :");
	int a = sc.nextInt();
	
	sc.nextLine();
	System.out.println("Enter your Country :");
	String c =sc.nextLine();
	
	System.out.println("Enter your played Matches :");
	int m = sc.nextInt();
	
	System.out.println("Enter your Runs :");
	int t = sc.nextInt();
		
	System.out.println("--------------Cricket Player Information-------------");
	
	playerName(p);
	
	age(a);
	
	country(c);
	
	matchesPlayed(m);
	
	totalRuns(t);
	
	battingAvg(m,t);
	}

	void playerName(String p) {
		System.out.println("Player Name :"+p);
	}
	
	void age(int a) {
		if(a>0) {
		System.out.println("Age :"+a);
		}else {
			System.err.println("Enter valid Age!!");
		}
	}
	
	void country(String c) {
		System.out.println("Country :"+c);
	}
	
	void matchesPlayed(int m) {
        if(m>0) {
		System.out.println("Matches Played :"+m);
        }else {
			System.err.println("Enter valid matchesPlayed!!");
        }
	}
	
	void totalRuns(int t) {
		if(t>0) {
		System.out.println("Total Runs :"+t);
		}else {
			System.err.println("Enter valid Runs!!");
		}
	}
	
	void battingAvg(int m ,int t) {
	    if(m>0&&t>0) {
		float s;
		s = m%t;
		System.out.println("Batting Average :"+s);
	    }else {
			System.err.println("Enter valid input!!");
	    }
	}
}
