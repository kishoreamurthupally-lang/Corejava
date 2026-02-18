// int [][] arr = {{1,2,3},{4,5,6}}  1+2,2+5,3+6    two it works like this
package com.Array4;

 

public class SumrowplusColumns {
	
	
    public static void main(String[] args) {
        int [][] arr = {
            {80, 50, 40}, 
            {10, 20, 30} 
            };
       

        for (int i = 0; i < arr[0].length; i++) {
            int sum = 0;
            for (int j = 0; j < arr.length; j++) {  //colum
                sum += arr[j][i];
            }
            System.out.println("Sum of column " + i + " = " + sum);
        }
    }
}
//
//✅ Column 0 (i = 0)
//j	arr[j][0]	sum
//0	80	80
//1	10	90
//
//🟩 Output → Sum of column 0 = 90
//
//✅ Column 1 (i = 1)
//j	arr[j][1]	sum
//0	50	50
//1	20	70
//
//🟩 Output → Sum of column 1 = 70
//
//✅ Column 2 (i = 2)
//j	arr[j][2]	sum
//0	40	40
//1	30	70
//
//🟩 Output → Sum of column 2 = 70
