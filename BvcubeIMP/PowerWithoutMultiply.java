package com.BvcubeIMP;
public class PowerWithoutMultiply {

    public static void main(String[] args) {

        int base = 2;
        int power = 5;
 
//        32
        int result = 1; 

        for (int i = 1; i <= power; i++) {

            int temp = 0;

            for (int j = 1; j <= base; j++) {
                temp = temp + result;   
                
//    0+1= 1 ,1+1=2, 2+2=4; 4+4=8,,8+8=16, 16+16=32 
            }

            result = temp;
        }

        System.out.println("Result = " + result);
    }
}


//
//JVM INTERNAL EXECUTION (STEP BY STEP)
//🟢 Initial Memory State
//base   = 2
//power = 5
//result = 1
//
//🔁 OUTER LOOP (i = 1)
//Before inner loop
//i = 1
//temp = 0
//result = 1
//
//INNER LOOP (j runs 2 times)
//j = 1
//temp = temp + result
//temp = 0 + 1 = 1
//
//j = 2
//temp = 1 + 1 = 2
//
//After inner loop
//result = temp = 2
//
//
//✔ After 1st power → 2¹ = 2
//
//🔁 OUTER LOOP (i = 2)
//Before inner loop
//temp = 0
//result = 2
//
//INNER LOOP
//j = 1
//temp = 0 + 2 = 2
//
//j = 2
//temp = 2 + 2 = 4
//
//After inner loop
//result = 4
//
//
//✔ After 2nd power → 2² = 4
//
//🔁 OUTER LOOP (i = 3)
//Before inner loop
//temp = 0
//result = 4
//
//INNER LOOP
//temp = 0 + 4 = 4
//temp = 4 + 4 = 8
//
//After inner loop
//result = 8
//
//
//✔ 2³ = 8
//
//🔁 OUTER LOOP (i = 4)
//temp = 0
//result = 8
//
//temp = 0 + 8 = 8
//temp = 8 + 8 = 16
//
//result = 16
//
//
//✔ 2⁴ = 16
//
//🔁 OUTER LOOP (i = 5)
//temp = 0
//result = 16
//
//temp = 0 + 16 = 16
//temp = 16 + 16 = 32
//
//result = 32
//
//
//✔ 2⁵ = 32
//
//🛑 Loop Ends (i > power)
//
//Final value:
//
//result = 32
//
//📌 FINAL OUTPUT
//32
//
//🧠 INTERNAL LOGIC IN ONE LINE
//Power = repeated multiplication
//Multiplication = repeated addition
//
//🧩 VISUAL FLOW (VERY IMPORTANT)
//result = 1
//↓
//result = result + result  (2 times)
//↓
//result = result + result  (2 times)
//↓
//result = result + result  (2 times)
//↓
//result = result + result  (2 times)
//↓
//result = result + result  (2 times)