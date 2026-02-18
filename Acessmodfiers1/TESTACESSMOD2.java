package com.Acessmodfiers1;


public class TESTACESSMOD2 {

	public static void main(String[] args) {
		
//ni constructor private ani vunte yo cannot create obj outside of class within package
//we cannot acessing private data outside  the class because private scope is within pc
	
///ststic= why static first means nuv obj create cheyali kavali clas that class scope is public
///instance = for blocks we cannot use private prot we use only two keys
             ///that static ,,synchronised		
/// default constructor	scope is = 	 within the package

///acessing private data not possible outside os package private scope is within pc	
//		Testaceesmod1  t = new Testaceesmod1 ();
//		System.out.println(t.a);
//		System.out.println(t.name);
//		t.method1();
		
		
		///acesssing default data outside the class within the package
		System.out.println("default*");
				TESTACESSMOD1  t = new TESTACESSMOD1 ();
				System.out.println(t.a1);
		    	System.out.println(t.name1);
		       	t.method2();

	}

}