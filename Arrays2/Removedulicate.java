package com.Arrays2;

public class Removedulicate {
	
	
	
	public static void main(String[] args) {
 
		int [] arr = {10,20, 30, 50,10,20};

		
		for(int i=0; i<arr.length;i++) {
			int count=0;

			for( int j=0; j<arr.length ;j++) {// j=0  GETTING ONLY UNIQUE VALUES,
                                                //				j=i+1   you get only duplicate value
				if(arr[i]==arr[j]) {
					
					count++;  //second 10 we take
				}
			}
			if(count==1) {
			System.out.println(arr[i]);	
			}
		}
		
}
}
 //0=10
// 10=10 yess
//10=0
//10=30
//10=50 noo
//10=10  yes
//10=20 noo  ala ani check cheyali  like  1=20  20=10,20=20,20=30,

	
