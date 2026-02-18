package com.basics;

public class Dinner {
	// static variable in class level
	static int box = 10;
	
	//instance variable in class level
	int box2=20;

	//Main method 
	public static void main(String[] sha) {
		// local variable in method level
		int box3=30;
		System.out.println("main method");
		
		//local variable accessing
		System.out.println(box3);
		
		//class level static variable accessing 
		System.out.println(box);
		
		//object creation
		Dinner v = new Dinner();
		//class level instance variable accessing by object reference 
		System.out.println(v.box2);
		
		//static method calling
		hello();
		//instance method calling by object reference 
		v.hii();
	}
	
	//Static method creation with no return type
	static void hello() {

		System.out.println("static hello ");
		//class level static variable accessing in static method
		System.out.println(box);
	}

	//instance method creation with no return type
	void hii() {
		System.out.println("instance  hii method");
		
		//class level static variable accessing in instance method
		System.out.println(box);
		
		//class level instance variable accessing in instance method
		System.out.println(box2);
	}

}
