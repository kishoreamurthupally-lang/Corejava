package com.Arrayinterview;

public class Slide {

	public static void main(String[] args) {


		
		int []arr= {1, 3,-3,2, 6, 3,7};
		
		int slide=4;
		
		for(int i=0; i<=arr.length-slide; i++) {
			
			int max=arr[i];
			
			for(int j=i; j< i +slide ; j++) {
				
				if(arr[j]>max) {
					
					max=arr[j];
				}
				
			}
			System.out.println(max);

			
		}
		
		
	}

}
