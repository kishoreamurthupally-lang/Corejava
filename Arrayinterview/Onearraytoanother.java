package com.Arrayinterview;

public class Onearraytoanother {

	public static void main(String[] args) {

//		arr2 → [0, 0, 0, 0] is empty

		int[] arr1 = {1, 2, 3, 4};
		int[] arr2 = new int[arr1.length];
		for (int i = 0; i < arr1.length; i++) {
		    arr2[i] = arr1[i];
		}
		for (int x : arr2) {
		    System.out.print(x + " ");
		}


	}

}

/// short cut

//int[] arr1 = {1, 2, 3, 4};
//int[] arr2 = new int[arr1.length];
//
//System.arraycopy(arr1, 0, arr2, 0, arr1.length);
//
//for (int x : arr2) {
//    System.out.print(x + " ");
//}
