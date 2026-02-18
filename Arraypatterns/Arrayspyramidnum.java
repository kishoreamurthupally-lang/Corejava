package com.Arraypatterns;

public class Arrayspyramidnum {

	public static void main(String[] args) {


		int arr [] = new int [5];
		
		for(int i=0;i<arr.length;i++) {
			
			arr[i]=i+1;
		}
		 for (int i = 0; i < arr.length; i++) {

	            for (int j = 0; j <= i; j++) {
	                System.out.print(arr[j] + " ");
	            }
	            System.out.println();
		}
	}

	
	
}
