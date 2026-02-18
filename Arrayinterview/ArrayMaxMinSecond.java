package com.Arrayinterview;
import java.util.Scanner;

public class ArrayMaxMinSecond {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        int min = arr[0];
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            // Find maximum
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            }
            /// seccondmax
            else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }

            ///// minimum
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Maximum  " + max);
        System.out.println("Minimum " + min);
        System.out.println("Second Largest " + secondMax);
    }
}
