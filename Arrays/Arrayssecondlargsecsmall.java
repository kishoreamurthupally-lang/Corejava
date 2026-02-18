package com.Arrays;
//
//1. Write a program to find the second largest and second smallest element in an array.
//
//input:- {13,12,6,19,17,15}
//
//output:- Second Largest:- 17
//         Second Smallest:-12

public class Arrayssecondlargsecsmall {

	public static void main(String[] args) {

		System.out.println("main method started");
		
		int[] arr= {13,12,6,19,17,15};
		int max=arr[0];

		int min=arr[0];
		
		int max1=arr[0];
		int min2=arr[0];

		for( int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}else if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println("max: "+max);
		System.out.println("min: "+min);


		for( int i=0;i<arr.length;i++) {
			if(arr[i]>max1 && arr[i]<max) {
				max1=arr[i];
			}
			else if(arr[i]<min2 && arr[i]>min) {
				min2=arr[i];
			}
		}
		System.out.println("max2: "+max1);
		System.out.println("min2: "+min2);

}}

//Array: {13, 12, 6, 19, 17, 15}
//Initial: max = 13, min = 13
//
//i	arr[i]	max	min	Explanation
//0	13	    13	 13	              First element → max and min initialized
//1	12  	13	12	       12   < min → update min
//2	 6	    13	6	           6 < min → update min
//3	19	    19	6	           19 > max → update max
//4	17	    19	6	           17 not > max, 17 not < min → no change
//5	15	    19	6	           15 not > max, 15 not < min → n
