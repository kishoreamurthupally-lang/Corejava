package com.Arrays;

public class Arraysdemo3 {

	public static void main(String[] args) {

		System.out.println("main method started");
		String[] name= new String[5];
		
		name[0]="abhishek";  /// nuv intializatio cheypothe it give null because your  working with String
		name[1]="virat";
		name[2]="dhoni";
		name[3]="gill";
		name[4]="sanju";
		
		//name[5]="sanju";  outof bounce

		// we must take int here fo loop base on index 0 to 4
		for(int i=0;i<name.length;i++) {
			System.out.println(name[i]);
		}

//		for(String name: names) {
//			System.out.println(name);
//		} 
//
//

	}

}
