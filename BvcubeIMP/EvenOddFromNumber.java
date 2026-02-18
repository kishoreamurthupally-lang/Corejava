package com.BvcubeIMP;
import java.util.ArrayList;
import java.util.List;

public class EvenOddFromNumber {

    public static void main(String[] args) {

        int num = 12345;

        List<Integer> digits = new ArrayList<>();

        while (num > 0) {
            digits.add(num % 10);
            num = num / 10;
        }

        int evenSum = 0;
        int oddSum = 0;

        for (int d : digits) {
            if (d % 2 == 0) {
                evenSum += d;
            } else {
                oddSum += d;
            }
        }

        System.out.println("even Sum = " + evenSum);
        System.out.println("Odd Sum  = " + oddSum);
    }
}
