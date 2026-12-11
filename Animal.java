package com.constructors;

//Parent class or super class
public class Animal {
	
	String breed ;
	int age;

	public static void main(String[] args) {
		System.out.println("Animal class started!!");
				
		System.out.println("Animal class ended!!");

	}

}


//Child class or sub class
class Dog extends Animal{
	
	String breed = "German Sherperd";
	int age = 5;
	
	public static void main(String[] args) {
		System.out.println("Dog class called!!");
		Dog d = new Dog();
		d.display();
		
	}
	
	void display() {
		System.out.println("Breed of the Dog :"+super.breed);
		System.out.println("Age of the Dog :"+super.age);
		System.out.println("Breed of the Dog :"+this.breed);
		System.out.println("Age of the Dog :"+this.age);
	}
}
