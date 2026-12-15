package com.constructors;


public class Employee {

	String empName;
    int  empId;
	double salary;
	static int count =101;
	String dept;
	
	public static void main(String[] args) {
		System.out.println("main method started!!");
		
		Employee e = new Employee("Harshitha",80000);
		e.display();
		
		Employee e1 = new Employee(e);
		e1.display();
		
		Employee e2 = new Employee(e1,"Resources");
		e2.display();
		
		System.out.println("Department Name:"+e2.dept);
		
		System.out.println("main method ended!!");
	}

	// Copy constructor copying from another copy constructor
	Employee(Employee  emp1,String dept){
		   System.out.println("Copy Constructor");
		   this.empName = emp1.empName;
		   empId = count++;
		   this.salary = emp1.salary;
		   this.dept = dept;
			
		}
	
	//Parameterized constructor
	Employee(String empName,double salary){
		System.out.println("Parameterized Constructor");
        this.empName = empName;
 	    empId = count++;
		this.salary = salary;
		
	}
	
	// Copy constructor
	Employee(Employee  emp){
	   System.out.println("Copy Constructor");
	   this.empName = emp.empName;
	    empId = count++;
	   this.salary = emp.salary;
		
	}
	
	void display() {
		System.out.println("Employee Name:"+empName);
		System.out.println("Employee Id:"+empId);
		System.out.println("Employee Salary:"+salary);
	}
}