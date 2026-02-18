package com.Arrays2;

///jagged array
///
public class Jaggedarray {

	public static void main(String[] args) {

		int [] [] num= new int [2][];//01
		num[0]=new int[3];//3   [01] start 0= 0  1 2

		num[1]=new int[4];//4   [01]  start 1=0 1 2 3 
		
		num[0][0]=10;
		num[0][1]=120;
		num[0][2]=30;
		
		num[1][0]=10;
		num[1][1]=50;
		num[1][2]=80;
		num[1][3]=90;
		
		for(int i=0 ; i<num.length;i++) {
			for(int j=0 ; j<num[i].length ;j++) {
				System.out.print(num [i][j]+ " ");
			}
			System.out.println();//moves to new line after each row
//			Without System.out.println();
//
//		output=	10 120 30 10 20 30 40
			
//	 that 	 j<num[i] = num[0] num[1]  =
			//num[0] = new int[3]; // → length = 3
//			num[1] = new int[4]; // → length = 4

		}
		
	}
}


