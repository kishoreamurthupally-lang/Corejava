package com.Array4;

public class PAscleTriangle {

    public static void main(String[] args) {

        int rows = 5; // total rows

        for (int i = 0; i < rows; i++) {
            for (int v = 0; v < rows - i; v++) {
                System.out.print(" ");
            }

            int number = 2; 

            for (int j = 0; j <= i; j++) {
               System.out.print(number + " "); //col
                number = number * (i - j) / (j + 1);
            }

            System.out.println();         }
    }
}

//Step (j)	Current number	Print	Formula → number = number * (i - j) / (j + 1)	Next number
//0	1	print → 1	1 * (4 - 0) / (0 + 1) → 4/1 = 4	4
//1	4	print → 4	4 * (4 - 1) / (1 + 1) → 4×3/2 = 6	6
//2	6	print → 6	6 * (4 - 2) / (2 + 1) → 6×2/3 = 4	4
//3	4	print → 4	4 * (4 - 3) / (3 + 1) → 4×1/4 = 1	1
//4	1	print → 1	(loop ends)	—