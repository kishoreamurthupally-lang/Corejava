package com.BvcubeIMP;
public class SortByLastDigit {

    public static void main(String[] args) {

        int[] arr = {23, 45, 12, 9, 37, 20};
        
//        arr = {23, 45, 12, 9, 37, 20}
//        Last digits = {3, 5, 2, 9, 7, 0}
        


        ///Bobble sort Like
        /// Bubble Sort LEFT  RIGHT compare chestundi

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
            	
/// final sort rry 20 12 23 45 37 9

            	//Already sorted elements ni malli check cheyyakunda optimize{- i]

                int lastDigit1 = arr[j] % 10;
                ///23 ÷ 10 = 2 remainder 3

                int lastDigit2 = arr[j + 1] % 10;
                
                ///45 ÷ 10 = 4 remainder 5

//                arr[3] = 37 → last digit = 7
//                		arr[4] = 20 → last digit = 0

                // int temp=37;
                
                if (lastDigit1 > lastDigit2) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    // 20, 37 
                    /// PASS 1 (i = 0) j <5 until  j value 4 caluculate reamainig also 
                }
            }
        }

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}


///  Simple way of Program

//Integer[] arr = {23, 45, 12, 9, 37, 20};
//
//Arrays.sort(arr, (a, b) -> (a % 10) - (b % 10));
//
//System.out.println(Arrays.toString(arr));