package com.Arrays;

//2.Write a Java program to find the sum of all elements in an array.

public class Arraysumofall {

	public static void main(String[] args) {

		int[] numbers =  { 10,20 ,30, 40,50};
		
		int totalnumber=0;

		double  avg=0;
		
		for(int i=0;i<numbers.length;i++) {
			//System.out.println(numbers[i]);
			totalnumber += numbers[i];
			
			avg = (double ) totalnumber/numbers.length;
			
			
		}
		System.out.print(totalnumber);
		System.out.print(avg);

	}
	

}
