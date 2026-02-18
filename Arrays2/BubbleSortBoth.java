package com.Arrays2;

public class BubbleSortBoth {

    public static void main(String[] args) {

        int[] arr = {80, 70, 60, 50, 40, 30, 20, 10};
        int temp = 0; //this decending order

        //asc
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) { // Swap if left > right
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted array in Ascending Order:");
        for (int a : arr) {
            System.out.print(a + " ");
        }
        System.out.println();

       //dsc
       for (int i = 0; i < arr.length; i++) {
          for (int j = 0; j < arr.length - i - 1; j++) {
               if (arr[j] < arr[j + 1]) { // Swap if left < right
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
               }
            }
        }

        System.out.println("Sorted array in Descending Order:");
        for (int a : arr) {
            System.out.print(a + " ");
        }
    }
}
