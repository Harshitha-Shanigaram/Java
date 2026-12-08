package com.constructors;

public class BankAccountDetails {
	
	String accountholder;
	String accountnumber;
	String accounttype;
	double balance;
	
	BankAccountDetails(){
		System.out.println("No-arg Constructor called!!");
	}
	
	BankAccountDetails(String accountholder,String accountnumber,String accounttype,double balance){
		System.out.println("Parameterized Constructor Called!!");
		this.accountholder = accountholder;
		this.accountnumber = accountnumber;
		this.accounttype = accounttype;
		this.balance = balance;
	}
	public static void main(String[] args) {
		
		System.out.println("main method started!");
		
		BankAccountDetails b = new BankAccountDetails();
		b.displayDetails();
		
		b.accountholder = "Sindhu";
		b.accountnumber = "899236N868";
		b.accounttype = "Savings";
		b.balance = 5400;
		b.displayDetails();
		
		BankAccountDetails b1 = new BankAccountDetails("Harshitha","2681297t3280","Savings",9800);
        b1.displayDetails();
		System.out.println("main method ended!!");

	}
	
	void displayDetails() {
		System.out.println("Account Holder :"+accountholder);
		System.out.println("Account Number :"+accountnumber);
		System.out.println("Account Type   :"+accounttype);
		System.out.println("Balance Amount :"+balance);
		System.out.println("------------------------------------");

	}

}
