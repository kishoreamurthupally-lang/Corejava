package com.Array3;

public class Star1 {

	public static void main(String[] args) {

		for(int i=1; i<=6; i++) {
			for(int j=6 ; j>= i ;j--) {  //1<=1 print only star  i=2  1<=2 ok j++ 2<=2 print *
				System.out.print("*");
			}
			System.out.println();  //  j++  j=2 2<=1   print jum to this line 
		}
	}

}
