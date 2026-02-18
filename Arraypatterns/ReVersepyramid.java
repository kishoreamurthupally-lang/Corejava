package com.Arraypatterns;

public class ReVersepyramid {

	public static void main(String[] args) {

		int[] arr = {1,2,3,4,5};
		
		for(int i=arr.length - 1; i>=0;i--) { //6-1
			for(int j=0;j<=i; j++) {
				System.out.print(arr[j]+ " ");
			}
			System.out.println();
		}
			
	}

}
