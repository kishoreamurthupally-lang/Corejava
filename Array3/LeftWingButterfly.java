package com.Array3;

public class LeftWingButterfly {
    public static void main(String[] args) {


        // 🔹 Upper half
        for (int i = 1; i <= 6; i++) {
            for (int j = i; j < 6; j++) { // print spaces
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) { // print stars
                System.out.print("*");
            }
            System.out.println();  // 1<=1 true //j++ 2<=1 false  come outside  i increment i=2
            //1<=2** print after j++  2<=2 false come out i=3
        }

        // 🔹 Lower half
        for (int i = 5; i >= 1; i--) {  // i= 6-1 is ok or i=5
            for (int j = i; j <=5; j++) { // print spaces
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) { // print stars
                System.out.print("*");//  i=5 1<=5 ,2,3,4,5<=5 ok ,6<=5 false come out i=4
            }
            System.out.println();
        }
    }
}
