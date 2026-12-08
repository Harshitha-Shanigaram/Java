package com.constructors;

public class Employee {
	
	String empName;
	int empId;
    String dept;
    double salary;
    
	public static void main(String[] args) {
		
		System.out.println("main method started!");
		
		Employee e = new Employee();
		e.display();
		
		e.empName = "Harshitha";
		e.empId   = 101;
		e.dept    = "Resources";
		e.salary  = 230000;
		e.display();
		
		Employee e1 = new Employee("Sindhu",102,"Information Technology",560000);
		e1.display();

		System.out.println("main method ended!");

	}
	
	Employee(){
		System.out.println("No Arg Constructor Called!!");
	}
	
	Employee(String empName,int empId,String dept,double salary){
		System.out.println("Parameterized Constructor Called!!");
		this.empName = empName;
		this.empId = empId;
		this.dept = dept;
		this.salary = salary;
	}
	
	void display() {
		System.out.println("------- Employee Details -------");
		System.out.println("Employee Name :"+empName);
		System.out.println("Employee ID   :"+empId);
		System.out.println("Department    :"+dept);
		System.out.println("Salary        :"+salary);
		System.out.println("--------------------------------");

	}

}
