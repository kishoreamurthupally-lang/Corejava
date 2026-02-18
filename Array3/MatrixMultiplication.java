package com.Array3;


//2.Write a Java program to multiply two matrices and display the resultant matrix. 
//input:- 3*3 matrices
//1 0 0
//1 0 0 
//0 1 0
//*
//0 1 0
//0 0 1
//0 0 1
//
//output:- 1 0 0
//         0 1 0
//         0 0 1


public class MatrixMultiplication {
    public static void main(String[] args) {
        int[][] A = {  //r
            {1, 0, 0},
            {0, 1, 0},
            {0, 0, 1}
        };

        int[][] B = {
            {1, 0, 0},//c
            {0, 1, 0},
            {0, 0, 1}
        };

        int[][] C = new int[3][3];

        // Multiply matrices
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        System.out.println("Resultant Matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
}

//Example for C[0][0]:
//C[0][0] = A[0][0]*B[0][0] + A[0][1]*B[1][0] + A[0][2]*B[2][0]
//        = 1*1 + 0*0 + 0*0
//        = 1
//        
//        		Example for C[0][1]:
//        		C[0][1] = A[0][0]*B[0][1] + A[0][1]*B[1][1] + A[0][2]*B[2][1]
//        		         = 1*0 + 0*1 + 0*0
//        		         = 0
//
//
