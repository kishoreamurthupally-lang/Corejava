package com.Acessmodfiers2;
import com.Acessmodfiers1.TESTACESSMOD1;



public class TESTACESSMOD3 {



	public static void main(String[] args) {

///can you acess testacessmodfier data  you crerate obj outside of another package you

/// must need your class is public  and you must need import that then your constructor

/// also public why means default scope is within the package that why public

/// then only you acess data outside of package 

///you dint have constrtor also you create obj 



///if class is public your block &default constructor scope is public

///	if the class is default your calss &default constr scope is public

	

		TESTACESSMOD1  t = new TESTACESSMOD1 ();

// even thoug if your class is public if datamembers and methods are default that

// you dint acess default data  outside of package 

///because default scope within the package

///		

//		System.out.println(t.a1);

//    	System.out.println(t.name1);

//       	t.method2();

		

		

		

		///accessing public  data outside the class & pakage also

		///if your data public class is default can you acess no 

  		System.out.println("public");

   	TESTACESSMOD1  t1 = new TESTACESSMOD1 ();

	System.out.println(t1.a3);

	System.out.println(t1.name3);

   	t.method3();

	}



}