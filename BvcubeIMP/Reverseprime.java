package com.BvcubeIMP;


/*Generate   n prime numbers such that  both the numbers  and its reverse  are prime 
input  n=5  out  2,3,5,7,13 
example :      if  13 is prime and its reverse also 31 is prime*/



public class Reverseprime {
	
	
	static boolean isprime(int n) {
		
		if(n <=1) {
			return false;
		}
		
		for(int i=2; i<=n/2;i++) {
			if(n%i==0) {
				
				return false;

			}
			
		}
		
		
		return false;
		
		
	}
	
	
	static int reverse(int n) {
		int rev=0;
		
		while(n>0) {
		
			rev=rev*10+ n%10;
			n= n/10;
			

		}
		
		return rev;

		
	}

	public static void main(String[] args) {


		System.out.println("main method started");
		
		 int n=5;
		 
		 int count=0;
		 int num=2;
		 
		 while(count<n) {
			 
			 if (isprime(num)) {
				 
	                int rev = reverse(num);
	                
	                
				 
			 }
		 }
		 
		 
		 
		
	}

}
