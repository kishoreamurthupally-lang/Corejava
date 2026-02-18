package com.Array3;

public class ReplaceIfIndexSumPrime {

    public static void main(String[] args) {

        int[][] arr = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        System.out.println("Original Matrix:");
        display(arr);

        int prime = 2; // first prime number

        // Traverse all elements
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                int sum = i + j;
                if (isPrime(sum)) {
                    arr[i][j] = prime;       // replace element
                    prime = nextPrime(prime); // get next prime
                }
            }
        }

        System.out.println("\nUpdated Matrix:");
        display(arr);
    }

    // 🔹 Method to check if a number is prime
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    // 🔹 Method to get next prime number
    public static int nextPrime(int num) {
        int next = num + 1;
        while (!isPrime(next)) {
            next++;
        }
        return next;
    }

    // 🔹 Method to display 2D array
    public static void display(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
