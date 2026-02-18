package com.BvcubeIMP;

public class Sumofarray {

    public static void main(String[] args) {

    	int[] arr = {10, 20, 30, 40, 50};
    	int sum = 0;
    	for (int i = 0; i < arr.length; i++) {
    	    sum += arr[i];
    	}
    	System.out.println("Sum = " + sum);
    	System.out.println("Average = " + (sum / arr.length));

    }
    
    

    
    
    
}


/// imp 
///System.out.println("********************");
//int num = 123;
//   int sum = 0;
//
//   while(num > 0) {
//       int digit = num % 10;   // extract last digit
//       sum = sum + digit;      // add digit to sum
//       num = num / 10;         // remove last digit
//   }
//
//   System.out.println("Sum = " + sum);
///
///}


//HOW IT WORKS (Easy)
//
//Number: 123
//
//Step 1:
//
//123 % 10 = 3 → sum = 3  
//123 / 10 = 12
//
//
//Step 2:
//
//12 % 10 = 2 → sum = 3 + 2 = 5  
//12 / 10 = 1
//
//
//Step 3:
//
//1 % 10 = 1 → sum = 6  
//1 / 10 = 0 → stop  final 6

          
          