package com.Arrayinterview;

public class Addingnum {

    public static void main(String[] args) {

        String s = "A1B12CD15f";
        int sum = 0;

        String[] arr = s.split("^[0-9]+"); 

        for (String n : arr) {
            if (!n.isEmpty()) {
                sum += Integer.parseInt(n);
            }
        }

        System.out.println(sum);
    }
}
