package com.Arraypatterns;

//
//Write a Java Program to Print Below Numerical Diamond Pattern
//
//1
//2 3
//4 5 6
//7 8 9 10
//4 5 6
//2 3
//1


public class NumericalDiamond {

	
    public static void main(String[] args) {

        int rows = 4;
        int num = 1;

        for (int i = 1; i <= rows; i++) { ///upper

            for (int j = i; j < rows; j++) {
                System.out.print(" ");
            }

            for (int k = 1; k <= i; k++) {
                System.out.print(num+  " ");///numbers
                num++;
            }

            System.out.println();
        }

        /// Bottom Half
        num = 4;              
        for (int i = rows - 1; i >= 1; i--) {/// restart from 4 

            for (int s = rows; s > i; s--) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(num+ " ");
                num++;
            }

            System.out.println();
            num = num - (2 * i - 1);

        }
    }
}
