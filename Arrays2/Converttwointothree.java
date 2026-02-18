package com.Arrays2;

// wap prrogram to  sum of two arrays into one array
//array 1. 123 ,,array2. 345  ,,array3..456

//wap program to  take two arrays stored into third array  this program{}
public class  Converttwointothree {

	public static void main(String[] args) {

		int [] a1= {10,20,30};
		int [] a2= {5,6,7};
		
		int []  a3 =new int [a1.length +a2.length];
		
		for(int i=0; i<a1.length;i++) {
			a3[i]=a1[i];			
			}
		for(int i=0; i<a2.length;i++) {
			a3[a1.length +i]=a2[i];			
			}
		for(int a:a3){
			System.out.println(a+ " ");
		}
		}
	
	
}
