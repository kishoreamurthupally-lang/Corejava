package com.Arrayinterview;

/// important 

//1.Write a Java Program to  Rotate Right Side (clockwise) of an Array based on the given n times
//if n is greater than arraylength then give me output as invalid rotation times
//input:-int arr[] ={1,2,3,4,5}; n=2
//output:-[4,5,1,2,3]


public class Arrayclockwise {

	public static void main(String[] args) {

		 int arr[] = {1, 2, 3, 4, 5};
	        int n = 2;  // number of rotations

	        if (n > arr.length) {
	            System.out.println("Invalid rotation times");
	        } 
		
			
	        for (int i = 1; i <= n; i++) {// here  2 rotation
	            int last = arr[arr.length - 1]; //5-1  =4  arr[4] = arr[3]   ,5-2=3  arr[3] = arr[2] 

	            for (int j = arr.length - 1; j > 0; j--) {
	                arr[j] = arr[j - 1];
	            }
	            
	            arr[0]=last; // n=2 two rotations  last element we give 5
	            
		
	}
	        for(int X:arr) {
	        	System.out.print(X+" ");
	        }
	}
	


	}	


	/*
	 * //READ THIS CAREFULLY //✅ Step 1 happens FIRST: //int last = arr[arr.length -
	 * 1]; //
	 *///
//At that time, array is:
//
//[5, 1, 2, 3, 4]
//
//
//So:
//
//last = 4
//
//
//✅ last variable stores 4 inside memory.
//✅ It will NOT change even if the array changes later.
//
//✅ Step 2 (Shift) happens AFTER storing last
//
//Shifting changes array to:
//
//[5, 5, 1, 2, 3]
//
//
//✅ BUT this does NOT affect last
//✅ last is still 4
//
//✅ Step 3: Put last at arr[0]
//arr[0] = last;   // last = 4
//
//
//So:
//
//[4, 5, 1, 2, 3]
//
//
////✅ That’s correct.
//
//


//✅ Initial Array
//arr = [1, 2, 3, 4, 5]
//n = 2
//
//
//We must rotate this 2 times clockwise.
//
//✅ ✅ OUTER LOOP
//for (int i = 1; i <= n; i++)
//
//
//i = 1 → 1st rotation
//i = 2 → 2nd rotation
//
//✅ ✅ ✅ ROTATION–1 (i = 1)
//✅ Step 1 — Store last element
//int last = arr[arr.length - 1];
//
//
//arr.length = 5 → arr[4] → 5
//
//✅ last = 5
//
//✅ Step 2 — Shift elements to right
//
//Loop:
//
//for (int j = arr.length - 1; j > 0; j--)
//
//
//j = 4,3,2,1
//
//Let’s show EACH step:
//
//j = 4
//arr[4] = arr[3];
//arr = [1, 2, 3, 4, 4]
//
//j = 3
//arr[3] = arr[2];
//arr = [1, 2, 3, 3, 4]
//
//j = 2
//arr[2] = arr[1];
//arr = [1, 2, 2, 3, 4]
//
//j = 1
//arr[1] = arr[0];
//arr = [1, 1, 2, 3, 4]
//
//
//✅ After shifting:
//
//[1, 1, 2, 3, 4]
//
//✅ Step 3 — Put last element at index 0
//arr[0] = last;   // last = 5
//
//
//So:
//
//✅ After rotation–1:
//
//arr = [5, 1, 2, 3, 4]
//
//✅ ✅ ✅ ROTATION–2 (i = 2)
//
//Initial array for 2nd rotation:
//
//[5, 1, 2, 3, 4]
//
//✅ Step 1 — Store last element
//last = arr[4] = 4
//
//
//✅ last = 4
//
//✅ Step 2 — Shift elements (again)
//j = 4
//arr[4] = arr[3];
//arr = [5, 1, 2, 3, 3]
//
//j = 3
//arr[3] = arr[2];
//arr = [5, 1, 2, 2, 3]
//
//j = 2
//arr[2] = arr[1];
//arr = [5, 1, 1, 2, 3]
//
//j = 1
//arr[1] = arr[0];
//arr = [5, 5, 1, 2, 3]
//
//
//✅ After shifting:
//
//[5, 5, 1, 2, 3]
//
//✅ Step 3 — Put last at index 0
//arr[0] = last;  // last = 4
//
//
//✅ After rotation–2:
//
//arr = [4, 5, 1, 2, 3]
//
//✅ ✅ ✅ FINAL OUTPUT after 2 rotations
//4 5 1 2 3
//
//✅ ✅ SUMMARY (SUPER SIMPLE)
//✅ Rotation 1 → moves 5 to front
//[1,2,3,4,5] → [5,1,2,3,4]
//
//✅ Rotation 2 → moves 4 to front
//[5,1,2,3,4] → [4,5,1,2,3]
//
//
//✅ FINAL ANSWER
//
//4 5 1 2 3

