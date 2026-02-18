package com.Arrays;

import java.util.Scanner;

public class ARRAYWITHSCANNER2 {

	public static void main(String[] args) {
		
//		int a;
//		System.out.println(a);
		//local variable jvm cannot provide default value
		
		//but array provide default values
		Scanner scanner= new Scanner(System.in);

		System.out.println("ENTER AN array size");
		int size =scanner.nextInt();
		
		int[] arr =new int[size];
		System.out.println(arr);
		
		System.out.println("read the element :" +size+ "time");
		for(int i=0;i<size;i++) {
        arr[i]=scanner.nextInt();			
		}
		
		System.out.println("represent the elements only even numbers");

		for(int i=0;i<size;i++) {
			if(arr[i] % 2 ==0)
			System.out.print(arr[i] + "  ");
	
			
			
		}
	}

}
///input out
//5 
//[I@5c647e05
//read the element :5time
//
//1
//2
//3
//4
//5
//represent the elements only even numbers
//2  4  
