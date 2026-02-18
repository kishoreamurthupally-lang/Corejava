package com.Arrays;

import java.util.Scanner;

public class Arraywithscanner {

	public static void main(String[] args) {

		Scanner scanner= new Scanner(System.in);
		
		System.out.println("enter a number");
		int num = scanner.nextInt();
		
		int[] prime= new int[num];
		System.out.println("number:"+num +"times");
		
		for( int i =0; i<num;i++) {
			prime[i]= scanner.nextInt();
			
		}
		for(int i=0; i<num; i++) {
			
			  boolean Status=true;
			  
			  if(prime[i]<=1) {
				  Status=false;
			  }
		
		
		for(int j=2; j<=prime[i]/2; j++) {
			
			if(prime[i]% j==0) {
				  Status=false;
                break;
				
			}
		}
		if(Status) {
			System.out.println(prime[i]+" ");
			
		}
		}
	}

}
