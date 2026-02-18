package com.Arrays;

//wap to represent array with ages
public class Arraysdemo1 {

	public static void main(String[] args) {

		System.out.println("main started");
		
		//declaration
		int[] ages;
		
		//declaration
		
//		Variable must provide either dimension expressions or an array initializer
//		ages = new int[];
		
		ages = new int[5];
		
		//intilalization
		
		ages[0]=21;
		ages[1]=23;
		ages[2]=22;
		ages[3]=20;
		ages[4]=21;
		
		//representation
		//		for(int i=0;i<ages.length;i++) {

		for(int i=0;i<5;i++) {
			System.out.println(ages[i]);
		}  //this is not structure program of aaray
		
		for(int age:ages) {
			System.out.println(age);
		}
	}

}
