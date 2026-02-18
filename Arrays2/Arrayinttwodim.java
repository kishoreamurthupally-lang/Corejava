package com.Arrays2;

//wap to print int $  string values in rows and colums
public class Arrayinttwodim {

	public static void main(String[] args) {

		int [][]  arr =new int [3][2];
		//012//01
		System.out.println(arr);
		System.out.println(arr.length);  // here 3
		//3   (0 1 2) rows
		System.out.println(arr[0].length);
		System.out.println(arr[1].length);//2 colum
		System.out.println(arr[2].length);


		//00 01
		//10 11
		//20 21
		
		arr[0][0]=10;
		arr[0][1]=20;

		arr[1][0]=30;		arr[1][1]=40; 		arr[2][0]=50; 		arr[2][1]=60;

//		arr[0] → {10, 20}
//        arr[1] → {30, 40}
//        arr[2] → {50, 60}
//	
//		When i = 0,
//				arr[i] = {10, 20}
//		 so arr[i].length = 2
//				→ inner loop runs for j = 0 and j = 1.
		
		
		for(int i=0; i<arr.length;i++) {
			for(int j=0; j<arr[i].length;j++) {
				System.out.println(arr[i][j]);

			}

			System.out.println();
		}

		

		
				}

}
