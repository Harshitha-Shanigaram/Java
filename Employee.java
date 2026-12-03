package com.javaintro;

public class Employee {
	
	static int count = 101;
	
	int Emp_Id;
	String Emp_Name;
	long Mobile_Number;
	String Dept_Name;
	float Base_Salary;
	float Total_Salary;
	byte Age;
	boolean Active;
	char Gender;
	float Bonus;
	
	static float a ;
	static float b ;
	
	static float c = a+b;
	
	public static void main(String[] args) {
		Employee e = new Employee();

		System.out.println("Employee: 1");
		e.Emp_Id = count++;
		e.Emp_Name = "Harshitha";
		e.Mobile_Number = 9876543210L;
		e.Dept_Name = "MANAGER";
		e.Base_Salary = 12000;
		e.Total_Salary = c;
		e.Age = 20;
		e.Active = true;
		e.Gender = 'F';
		e.Bonus = '5000';
		
		
	}

}
