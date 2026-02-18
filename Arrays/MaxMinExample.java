package com.Arrays;


public class MaxMinExample {
    public static void main(String[] args) {
        int[] maxmin = {10, 18, 9, 8, -4, -5, 12};

        int max = maxmin[0];
        int min = maxmin[0];

        for (int i = 0; i < maxmin.length; i++) {
            if (maxmin[i] < min) {    //i =0 means index values o is 10 ,1 is 18
                min = maxmin[i];      //10<10 no,, 18<10 nooo,,9<10 yes  now update,,8>9 yes
            }
            if (maxmin[i] > max) {
                max = maxmin[i];
            }
        }
        

        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);
    }
}
