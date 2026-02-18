package com.Arrays;

import java.util.Scanner;

public class Arraywithprimenumbers {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("ENTER ARRAY SIZE:");
        int size = scanner.nextInt(); //size  8

        int[] arr = new int[size];

       System.out.println(size);
       
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();     // e.g. 3 4 5 6 7 8 9 11
            
        }/// Final array = [3, 4, 5, 6, 7, 8, 9, 11]

        System.out.println("Prime numbers in the array:");

        for (int i = 0; i < size; i++) {
            boolean status = true;

            if (arr[i] <= 1) {   //if   0 or lessthan 1  that not primee no
                status = false;
            } 
            	
            	
                for (int j = 2; j <= arr[i]/2; j++) {  //    2 <=  1  noo  out of the loop and  print prime  status arr[i] }<=2 go inside
                    if (arr[i] % j == 0) {  //  [4 % 2 =0 //then false no print
                        status = false;  
                        break;
                    }
                    
                    
                }
                if (status) {
                    System.out.println(arr[i]);
                }
            }
       

           
        }
    
}

//Example 2: arr[i] = 5
//arr[i] = 5
//j = 2
//
//
//➡️ Check: 2 <= 5/2 → 2 <= 2 ✅ True
//
//➡️ Now divide:
//arr[i] % j = 5 % 2 = 1
//
//Division on paper:
        
//        1️⃣ arr[i] = 3
//
//        		Start: status = true
//
//        		3 > 1 → check divisibility
//
//        		j = 2 → 3 % 2 = 1 → not divisible → status stays true
//
//        		Loop ends (2 > 3/2 = 1)
//
//        		status = true → print 3 ✅

//  input      8
       // 3 4 5 6 7 8 9 11   
      
