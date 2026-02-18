package com.basics;

public class Demo01 {
	int a = 10;
	static int b = 20;

	public static void main(String[] args) {
		System.out.println(b);
		Demo01 v = new Demo01();
		System.out.println(v.a);
		//method();
	}

	public static void method() {
		// static method we can called int a static way
		// method01();
		Demo01 v1 = new Demo01();
		// we can create object only when ever we can access the instance method inside
		// a static method

	}
	{
		System.out.println("hi");
	}
	static {
		System.out.println("hello");
	}

}