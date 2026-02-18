package com.Arrays2;

//reversing each number in an array
public class A {

	public static void main(String[] args) {

		int [] arr= {100,20, 300, 40, 50};
		
		for(int i=0;i<arr.length;i++) {
			String str="";
			while(arr[i]>0) {
				int rem=arr[i]%10; // 0  10%10=0,1%10=1
				arr[i]=arr[i]/10;  // 10 , 1, 0
				str=str+rem;
			}
			System.out.print(str+" ");
		}
	            
		
	}

}
//ep-by-step:
//
//Initial state: arr[i] = 100, str = ""
//
//Iteration 1:
//
//rem = arr[i] % 10 = 100 % 10 = 0
//
//str = str + rem = "" + 0 = "0"
//
//arr[i] = arr[i] / 10 = 100 / 10 = 10
//
//Iteration 2:
//
//rem = arr[i] % 10 = 10 % 10 = 0
//
//str = str + rem = "0" + 0 = "00"
//
//arr[i] = arr[i] / 10 = 10 / 10 = 1
//
//Iteration 3:
//
//rem = arr[i] % 10 = 1 % 10 = 1
//
//str = str + rem = "00" + 1 = "001"
//
//arr[i] = arr[i] / 10 = 1 / 10 = 0 → loop stops
//
//✅ Result: "001"
//
