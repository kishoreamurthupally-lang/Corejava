package com.Arrayinterview;

public class Secondlargest {

	public static void main(String[] args) {

		int[] arr = {10, 20, 4, 45, 99};
		int largest = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;

		for (int n : arr) {
		    if (n > largest) {  ///here ni starting element  like 10 after 20> 10 yaa  here 20  largest  10 is second
		        second = largest;
		        largest = n;
		    } else if (n > second && n != largest) {/// && n != largest if no this also work
		        second = n;
		    }
		}
		System.out.println("Second largest = " + second);

	}

}

//Step	n (current element)	Condition checked	largest (after)	second (after)	Explanation
//1️⃣	10	n > largest → 10 > -∞ ✅	10	-∞	10 becomes new largest
//2️⃣	20	n > largest → 20 > 10 ✅	20	10	20 is new largest, 10 becomes second
///3️⃣	4	n > largest → 4 > 20 ❌
///n > second → 4 > 10 ❌	20	10	No change
//4️⃣	45	n > largest → 45 > 20 ✅	45	20	45 is new largest, 20 moves to second
//5️⃣	99	n > largest → 99 > 45 ✅	99	45	99 is new largest, 45 moves to second