package com.Array3;

public class Twodim {

	public static void main(String[] args) {

		int [] [] arr = {{10,20,30},{40,130,120},{40,50,60}};
		System.out.println(arr);
		
		for(int i=0; i<arr.length;i++) {
			for(int j=0; j<arr[i].length;j++) {
				System.out.println(arr[i][j]);

			}

			System.out.println();
			
			for(int[] a1:arr) {   // i have two dim covert 1 int []  you have three  covrt two dim int [] []
				for(int a:a1) {
					System.out.println(a+ " ");
				}
			}
		}

	}

}
