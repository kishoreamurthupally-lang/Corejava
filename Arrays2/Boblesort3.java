package com.Arrays2;

public class Boblesort3 {

    public static void main(String[] args) {

        int [] arr = {15, 16, 6, 8, 5};
        int size = arr.length;
        int temp = 0;

        System.out.println("Before sorting:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println("\n");

        for (int i = 0; i < size - 1; i++) {
            System.out.println("Pass " + (i + 1) + ":");
            
            for (int j = 0; j < size - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) { // asc
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }

                System.out.print("  After comparing index " + j + " and " + (j + 1) + ": ");
                for (int num : arr) {
                    System.out.print(num + " ");
                }
                System.out.println();
            }
            System.out.println();
        }

        System.out.println("After sorting:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
