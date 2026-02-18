package com.BvcubeIMP;

///imp
public class EasyRotate {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;

        for(int i = 0; i < k; i++) {
            int last = arr[arr.length - 1];

            for(int j = arr.length - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }

            arr[0] = last; }

        for(int n : arr) {
            System.out.print(n + " ");
        }
    }
}

//
//arr.length - 1 = 4 → last index
//So:
//
//last = 5
//
//2️⃣ Shift all numbers to the right by 1
//for(int j = arr.length - 1; j > 0; j--) {
//    arr[j] = arr[j - 1];
//}
//
//
//Meaning:
//
//arr[4] = arr[3]  → 4
//arr[3] = arr[2]  → 3
//arr[2] = arr[1]  → 2
//arr[1] = arr[0]  → 1
//
//
//Now array becomes:
//
//[1, 1, 2, 3, 4]
//
//3️⃣ Put last element at first position
//arr[0] = last;
//
//arr[0] = 5
//
//
//Now array becomes:
//
//[5, 1, 2, 3, 4]
//
//
//✔ This is 1 rotation
//
//🔵 Inside Outer Loop — Step 2
//
//Now repeat same steps:
//
//1️⃣ last = arr[4] = 4
//2️⃣ Shift right:
//arr[4] = arr[3] → 3
//arr[3] = arr[2] → 2
//arr[2] = arr[1] → 1
//arr[1] = arr[0] → 5
//
//
//Array becomes:
//
//[5, 5, 1, 2, 3]
//
//3️⃣ arr[0] = last → 4
//
//Final array:
//
//[4, 5, 1, 2, 3]
//
//⭐ FINAL OUTPUT
//4 5 1 2 3