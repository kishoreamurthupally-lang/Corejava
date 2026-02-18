package com.Arraypatterns;


//1.Write a Java Program to Print below Palindrome Pattern?
//
//		   1
//		  121
//		 12321
//		1234321
//

public class PalindromePattern {
    public static void main(String[] args) {
        int rows = 4; // number of rows

        for (int i = 1; i <= rows; i++) { //4 rows

            for (int s = i; s < rows; s++) {  //  spaces
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {   //IncrementInstruction 12344
                System.out.print(j);
            }

            for (int j = i - 1; j >= 1; j--) {//   1-1 =0 loop false
                System.out.print(j);
            }
            
//            Prints decreasing numbers (mirror side of the pyramid).
//            Starts from i - 1 down to 1.
//            Exam
//            Row 1 → none (since i−1 = 0)
//            Row 2 → 1
//            Row 3 → 21
//             Row 4 → 321

            System.out.println();
    }
}
}

