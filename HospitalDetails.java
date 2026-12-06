package com.javafundamentals;

import java.util.Scanner;

public class HospitalDetails {
	
	String name;
	int age;
	String disease;
	int roomno;
	String docname;

	Scanner sc = new Scanner(System.in);
	
	void main(String[] args) {
		
	HospitalDetails h = new HospitalDetails();
		
	System.out.println("Enter your name :");
	h.name = sc.nextLine();
	
	System.out.println("Enter your age :");
	h.age = sc.nextInt();
	
	sc.nextLine();
	System.out.println("Enter your disease :");
	h.disease = sc.nextLine();
	
	System.out.println("Enter your room no :");
	h.roomno = sc.nextInt();
	
	sc.nextLine();
	System.out.println("Enter your doctor name :");
	h.docname = sc.nextLine();
	
	System.out.println("-----------------------Hospital Details---------------");
	
	System.out.println("Patient Name :"+h.getPatientName());
	
	System.out.println("Age :"+h.getAge());

	System.out.println("Disease Name :"+h.getDiseaseName());

	System.out.println("Room Number :"+h.getRoomNo());

	System.out.println("Doctor Name :"+h.getDoctorName());

	

	}

	String getPatientName() {
		return name;
	}
	
	int getAge() {
		return age;
	}
	
	String getDiseaseName() {
		return disease;
	}
	
	int getRoomNo() {
		return roomno;
	}
	
	String getDoctorName() {
		return docname;
	}
}
