package com.Array4;
public class FrequencyCount {

//	4 → 3 times  
//	5 → 2 times  
//	6 → 2 times  
//	7 → 1 time

	
    public static void main(String[] args) {

        int arr[] = {4, 5, 4, 6, 5, 4, 7, 6};

        System.out.println("Element | Frequency");
        System.out.println("-------------------");

        for (int i = 0; i < arr.length; i++) {

            int count = 1;

            boolean visited = false;
            
            for (int k = 0; k < i; k++) {
                if (arr[k] == arr[i]) {
                    visited = true;
                    break;
                }
            }

            if (visited)
                continue;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            System.out.println("   " + arr[i] + "    |     " + count);
        }
    }
}
