package com.Array3;

//without using sort  use selection sort
public class Sorttherow2 {

	public static void main(String[] args) {

		int[][] arr = { { 17, 19, 11 }, { 31, 23, 29 }, { 97, 51, 43 } };

		int temp=0;
		System.out.println("Original Array:");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {  //this i loop j loop constant i=0 is 17 j=0 is 17 this two lopp base cheskono
				  //   ni k loop   ++ avuthun vuntadhi until yourindex value 0,1,2
				for(int k=j+1;k<arr.length;k++) {
					if (arr[i][j] > arr[i][k]) {

						 temp = arr[i][j];
						arr[i][j] = arr[i][k];
						arr[i][k] = temp;
					}
				}
			}
		}

		for(int []  a:arr) {
			for(int b:a) {
				System.out.print(b+" ");
			}
			System.out.println();
		}
		

		
		}
	}
//
//Step-by-Step Walkthrough for i=0
//✅ First iteration:
//
//j = 0
//
//So arr[i][j] = arr[0][0] = 17
//
//Now inner loop:
//
//k = j + 1 = 1
//→ arr[i][k] = arr[0][1] = 19
//
//👉 Compare: 17 > 19? ❌ → no swap.
//
//Next:
//
//k = 2
//→ arr[i][k] = arr[0][2] = 11
//
//👉 Compare: 17 > 11? ✅ YES
//→ Swap these two.
