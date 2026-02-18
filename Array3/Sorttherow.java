package com.Array3;

//1.Write a Java program to sort each row of a 2D array in ascending order. 
//input:- 17 19 11 
//        31 23 29
//        97 51 43 

//output: 11 17 19 
//        19 23 31 
//        43 51 97

//Row	Column 0	Column 1	Column 2
//0	17	          19	        11
//1	31	          23	       29
//2	97	          51	       43


import java.util.Arrays;

public class Sorttherow {

	public static void main(String[] args) {
		 int[][] arr = {
		            {17, 19, 11},
		            {31, 23, 29},
		            {97, 51, 43}
		        };
		
		 System.out.println("Original Array:");
	        for (int i = 0; i < arr.length; i++) {
	            for (int j = 0; j < arr[i].length; j++) {
	                System.out.print(arr[i][j] + " ");
	            }
	            System.out.println();
	        }
	       for(int i=0;i<arr.length;i++) {
	    	   Arrays.sort(arr[i]);
	       }
	       
	       System.out.println("sort each row asending");
	       for (int i = 0; i < arr.length; i++) {
	            for (int j = 0; j < arr[i].length; j++) {
	                System.out.print(arr[i][j] + " ");
	            }
	            System.out.println();
	        }
	}

}
