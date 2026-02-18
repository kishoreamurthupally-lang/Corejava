//✅ Rows:
//1️⃣ {1,2,3}
//2️⃣ {4,5,6}
//3️⃣ {7,8,9}
//
//➡️ So there are 3 rows.
//Columns per row:
//
//Row 1 → 3 columns (1, 2, 3)
//
//Row 2 → 3 columns (4, 5, 6)
//
//Row 3 → 3 columns (7, 8, 9)
package com.Array4;


public class Sumofrowcol {
    public static void main(String[] args) {

        int [][] arr = {{1,2,3},{4,5,6},{7,8,9}}; // 3 colum like 1,4,5 { 3 rows like 123,345,678 
        
        int rowSum, colSum;

        for (int[] a : arr) {
            for (int b : a) {
                System.out.print(b + " ");//index  array length
            }
            System.out.println();
        }

        for (int i = 0; i < arr.length; i++) {
            rowSum = 0;
            colSum = 0;

            for (int j = 0; j < arr[i].length; j++) {
                rowSum += arr[i][j];   // sum of each row
                colSum += arr[j][i];   // sum of each column
            }

            System.out.println("Row " + i + " sum = " + rowSum);
            System.out.println("Column " + i + " sum = " + colSum);
        }
    }
}

//Column →
//0   1   2
//Row 0:  1   2   3
//Row 1:  4   5   6
//Row 2:  7   8   9
