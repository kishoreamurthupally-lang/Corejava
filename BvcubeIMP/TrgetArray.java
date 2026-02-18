package com.BvcubeIMP;

public class TrgetArray {

	public static void main(String[] args) {

		////imp

		int [] arr= {1,2,3,4};
		
		int target=12;
		int count=0;

		for(int i=0; i<arr.length; i++) {
			for(int j=i+1 ;j<arr.length;j++) { // length 4  index 3
				
				if(arr[i]+arr[j]==target) {
					
					count++;
				}
			}
			
			
		}
		System.out.println(count);

	}

}
