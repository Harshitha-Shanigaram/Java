package com.constructors;

public class StudentMarks {
	
	String name;
	int rollnumber;
	int subject1;
	int subject2;
	int subject3;
	
	StudentMarks(){
		System.out.println("No Arg Constructor Called!");
	}
	
	StudentMarks(String name,int rollnumber,int subject1,int subject2,int subject3){
		System.out.println("Parameterized Constructor called!!");
		this.name = name;
		this.rollnumber = rollnumber;
		this.subject1 = subject1;
		this.subject2 = subject2;
		this.subject3 = subject3;
	}

	
	 public static void main(String[] args) {

		System.out.println("main method started!");
				
		StudentMarks s = new StudentMarks();
		s.display();                            //Default values will display

		s.name = "Harshitha";                  //Initialize values manually
		s.rollnumber = 101;
		s.subject1 = 78;
		s.subject2 = 87;
		s.subject3 = 90;
		s.display();
		
		StudentMarks s1 = new StudentMarks("Sindhu",102,84,75,99);       //Initializing values with parameters
		s1.display();
		
		
		System.out.println("main method ended!");
	}
	
	int totalMarks() {
		 int t = subject1 +subject2+subject3;
		 return t;
	 }
	
	void display() {
		System.out.println("Student Name :"+name);
		System.out.println("Student RollNumber :"+rollnumber);
		System.out.println("Subject1 Marks :"+subject1);
		System.out.println("Subject2 Marks :"+subject2);
		System.out.println("Subject3 Marks :"+subject3);
		System.out.println("Total Marks :"+totalMarks());
		System.out.println("Average Marks :"+(float) totalMarks()/3);
        System.out.println("--------------------------------------");
        

	}

}
