package com.basics;

public class Blocks {
	static void method() {
		
	}
	void instance() {
		
	}
	static int a=10;
	int b=20;
	//  static Blocks n = new Blocks();
	 
	 //in class level if we want to run instance method we put that instance method static
			//	static {
//		System.out.println("HI static block");
//	}
//	{
//		System.out.println("hello instance block");
//	}
// we can call static variables in static methods only.
	// we cannot call instance methods in static methods.
	//by using static object we can call instance metod in static method
	
	static void method1() {                                     // this static method we cannot call in main method
		Blocks n = new Blocks();//this instance method in static//because stati static
		 n.instance1();                                         //
		System.out.println("static method");                     //
		//System.out.println(a);
	}
	// we can call instance variables in instance methods only.
	// we can call static methods in instance methods.
	
	
	void instance1() {                         //this also we cannot call in main method
		System.out.println("instance method");
		method1();
		System.out.println(b);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		method1();
		Blocks p = new Blocks();
		p.instance1();
		
		
		
		}
		
	}


