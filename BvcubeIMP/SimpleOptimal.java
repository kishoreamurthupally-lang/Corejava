package com.BvcubeIMP;

import java.util.Arrays;

public class SimpleOptimal {
	
    public static void main(String[] args) {

        int[] arr = {2, 3, 4, 5, 6};
        int capacity = 10;

        Arrays.sort(arr);   // Sort array: 2,3,4,5,6

        int left = 0;                  
        int right = arr.length - 1;     
        int containers = 0;

        while (left <= right) {
            int sum = arr[right];       
            right--;

            // try to add smallest items into this container
            if (left <= right && sum + arr[left] <= capacity) {
                sum += arr[left];
                left++;
            }

            if (left <= right && sum + arr[left] <= capacity) {
                sum += arr[left];
                left++;
            }

            if (left <= right && sum + arr[left] <= capacity) {
                sum += arr[left];
                left++;
            }

            containers++;
        }

        System.out.println("Containers = " + containers);
    }
}



