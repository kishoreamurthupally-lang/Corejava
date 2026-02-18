package com.basics;

public class Blocks01 {
	//block start execution with static only
	
	//when ever we are create an object in a static way instance block will executed beore the static block and main method
	
	//static Blocks01 v = new Blocks01();
	
    //static block is executed when ever the class is loaded,it will executed before the main method
	
	//whenever we write static in class level or mmain method after wherever before main method mudhe excute first
	//same way as instance also
	
	static {
		System.out.println("hello static ");
	}
	//instance method is executed when ever the object is creatde
	{
		System.out.println("hello instance");
//instance ki static ani ichi object create chestamo apudu instance mundhu excute first
	}

	public static void main(String[] args) {
		System.out.println("hello  ");
		Blocks01 v = new Blocks01();
	}
	static {
		System.out.println("hello static 2 ");
	}

}
