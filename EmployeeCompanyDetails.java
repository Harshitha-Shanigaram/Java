package com.javafundamentals;


//With Return type + No Parameters

public class EmployeeCompanyDetails {

	void main(String[] args) {
		
	
    System.out.println("-------------Employee Company Details	---------------");
    
    System.out.println("Employee Name :"+getEmpName());
    
    System.out.println("Employee ID :"+getEmpId());
    
    System.out.println("Department Name :"+getDeptName());
    
    System.out.println("Salary :"+getSalary());
    
    System.out.println("Working Hours :"+getWorkingHours());
		
	}
	
	int getEmpId() {
		return 101;
	}

	String getEmpName() {
		return "Harshitha";
	}

	String getDeptName() {
		return "Resources";
	}
	
	double getSalary() {
		return 12000;
	}
	
	int getWorkingHours() {
		return 12;
	}
}
