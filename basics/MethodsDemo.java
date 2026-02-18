package com.basics;

public class MethodsDemo {
static MethodsDemo p = new MethodsDemo();
//static void method 2
	public static void main(String[] args) {
	System.out.println("main method started");
method1();

	}

	static void method1() {

		System.out.println("static method1");
p.instance3();
p.instance4();
	}

	static void method2() {
		System.out.println("static method2");
	}

	void instance3() {
		System.out.println("instance method3");
	}

	void instance4() {
		System.out.println("instance method4");
	}
}
