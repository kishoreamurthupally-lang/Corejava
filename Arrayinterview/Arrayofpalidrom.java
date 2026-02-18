package com.Arrayinterview;

public class Arrayofpalidrom {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 1};
        boolean isPalin = true;

        // Check palindrome
        for (int i = 0; i < arr.length / 2; i++) {
            if (arr[i] != arr[arr.length - 1 - i]) {
                isPalin = false;
                break;
            }
        }
//        arr = {1, 2, 3, 2, 1}
//        arr.length = 5
//        arr.length / 2 = 2   // so loop runs i = 0, 1

        // Print array
        System.out.print("Array: ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();

        // Result
        System.out.println(isPalin ? "Palindrome" : "Not Palindrome");
    }
}
//
//When i = 0
//
//➡️ arr[i] = arr[0] = 1
//➡️ arr[arr.length - 1 - i] = arr[5 - 1 - 0] = arr[4] = 1
//✅ Both are the same → no issue.
//
//🟢 When i = 1
//
//➡️ arr[i] = arr[1] = 2
//➡️ arr[arr.length - 1 - i] = arr[5 - 1 - 1] = arr[3] = 2
//✅ Both are the same → still palindrome.

