package com.Acessmodfiers1;

//interface is bluprint of class
//public you can use  but then your class is default why means your calss and interface two
//at a time no public your ni public type  name and file name must be same
///your can write class inside interface also then you use public key also
interface Test {
	
}

//interface also no use private,,protected,final 
public class TESTACESSMOD1 {
	 
	 ///private we dint use blocks
	    static {
		 System.out.println("staic block");
	 }
	  
	  {
		  System.out.println("instance block");
	  }
	  
	  
//	  public Testaceesmod1 () {
//		  System.out.println(" no arg constructor from public");
//	  }
	  
	  
	  ///public data members
	  public int a3=40;
	  public String name3="krishi";
	  
	  //abstract we dint give varabkes
	// public abstract int a3=40;
	  
	  
	  ///public method
	  public void method3() {
		 System.out.println("method3");
	  }
	 
	 
	 
	 //private we use constructor also
//ni constructor private ani vunte yo cannot create obj outside of class within package
///this default constructor
	public   TESTACESSMOD1 () {
		 
		 System.out.println("no arg constructor from default");
	 }
	  
	  
	 
	 ///private data members  yes
	 /////protected also
//	 private int a=10;
//	 private String name="krish";
	 
	  
	  ///default data
	   int a1=10;
	 String name1="varshi";
		 
	 
	 // private method yes
	 //protected also
//	 private void method1() {
//		 
//	 }
	 
	 ///default method
	 void method2() {
		 System.out.println("method2");

	 }

	//private we cannot use for class
	//protected also no use
///llegal modifier for the class Testaceesmod1; only public, abstract & final
///<default>,,strictfp are permitted
	public static void main(String[] args) {

		System.out.println("main started");
		
		//System.out.println(10/0);
//eroorror=java.lang.ArithmeticException: / by zero	
		System.out.println(10.5/0);
		//itribilies standard base cheskoni  = INFINITY 
		
		///acessing private data within the class
    //System.out.println("private");
//		Testaceesmod1  t = new Testaceesmod1 ();
//		System.out.println(t.a);
//		System.out.println(t.name);
//		t.method1();
		
		
		///acesssing default data within the class
		System.out.println("default");
		TESTACESSMOD1  t = new TESTACESSMOD1 ();
		System.out.println(t.a1);
  	System.out.println(t.name1);
     	t.method2();
     	
     	
    ///acesssing public  data within the class
    		System.out.println("public");
     	TESTACESSMOD1  t1 = new TESTACESSMOD1 ();
		System.out.println(t1.a3);
  	System.out.println(t1.name3);
     	t.method3();
		
	}
	
	///inner class inside the class
	/////here iinner we use private ,protected ,,public
	private class test{
		
	}
	
	

}