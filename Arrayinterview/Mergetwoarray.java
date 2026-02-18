package com.Arrayinterview;

public class Mergetwoarray {

    public static void main(String[] args) {

        int[] a = {1, 2, 3};//012
        int[] b = {4, 5, 6};
        int[] c = {7, 8, 9};



        // Create new array with combined size
        int[] d = new int[a.length + b.length+c.length];
        int k = 0;

        for (int i : a) {
            d[k++] = i;
        }

        for (int i : b) {
            d[k++] = i;
        }
        for (int i : c) {
            d[k++] = i;
        }

        for (int x : d) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}


///4️⃣ Inside loop → c[k++] = i;
//
//Let’s see what happens step by step:
//
///Step	i (from a)	k (before)	Action	c array after assignment	k (after)
//1	1	0	c[0] = 1	{1, 0, 0, 0, 0, 0}	1
//2	2	1	c[1] = 2	{1, 2, 0, 0, 0, 0}	2
//3	3	2	c[2] = 3	{1, 2, 3, 0, 0, 0}	3


///✅ After this loop ends:
//c → {1, 2, 3, 0, 0, 0}
//and k = 3 (next position is ready for next array b).
