package com.Arrays2;

import java.util.Scanner;


public class ArraytwoString {

	public static void main(String[] args) {

		Scanner scanner= new Scanner(System.in);
		
		System.out.println("enter a row");
		int r =scanner.nextInt();
		System.out.println("enter a colum");
		int c=scanner.nextInt();
		
		String [][] names=new String[r][c];
		
		  names[0][0] = "Kishore";
	        names[0][1] = "varshitha";

	        names[1][0] = "Mani";
	        names[1][1] = "Sita";

	        names[2][0] = "satish";
	        names[2][1] = "Priya";
	        
		for(int i=0 ; i<r;i++) {
			for(int j=0 ; j<c;j++) {
				System.out.println(names [i][j]+ " ");
			}
			System.out.println();
		}
	}

}
