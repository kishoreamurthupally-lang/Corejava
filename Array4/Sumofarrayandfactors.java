package com.Array4;

//Write a Java program to find and display the sum of digits of each element in an array,
//and then print all the factors of that sum.
public class Sumofarrayandfactors {

	
	static int sumelement(int num) {
		
		int sum=0;
		
		int rev=0;
		
		while(num!=0) {
			
			rev=num%10;
			num=num/10;
			sum=sum+rev;
		}
		return sum;
	}
	
	  static int fact(int num1) {
		

		 for(int i=1;i<=num1;i++) {
			if(num1%i==0) {
			System.out.print(i+ " ");

			}	

		}
			System.out.println();
	        System.out.print("Factors of " + num1 + " → ");


		 return num1;
		
	}
	public static void main(String[] args) {

		  int arr[]= {23,45,35,87};
		

		   for(int i=0;i<arr.length;i++) {
			  int sum= sumelement(arr[i]);

	        System.out.println("Number: " + arr[i] + " → Sum of digits: " + sum);

			fact(sum);
			System.out.println("");
		}
		
	}

}
//🟢 3️⃣
//if(num1 % i == 0)
//
//
//👉 % means remainder.
//If the remainder is 0, it means i divides num1 completely (no remainder).
//So, that i is a factor of num1.
//
//🔹 Example:
//If num1 = 6
//→ 6 % 1 == 0 ✅
//→ 6 % 2 == 0 ✅
//→ 6 % 3 == 0 ✅
//→ 6 % 4 == 2 ❌
//→ 6 % 5 == 1 ❌
//→ 6 % 6 == 0 ✅
//
//✅ Factors are → 1, 2, 3, 6
//
//🟢 4️⃣
