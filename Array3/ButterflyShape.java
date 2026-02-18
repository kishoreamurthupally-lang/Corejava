package com.Array3;

public class ButterflyShape {
    public static void main(String[] args) {

        int n = 6;  // size of the butterfly

        //  Upper half
        // Left stars

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Spaces between wing
            for (int j = i; j < n; j++) {
                System.out.print("  "); // 2 spaces
            }

            // Right stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println(); // next line
        }

        // Lower half
        // Left stars
        
       
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Spaces between wings
            for (int j = i; j < n; j++) {
                System.out.print("  ");
            }

            // Right stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println(); // next line
        }
    }
}
