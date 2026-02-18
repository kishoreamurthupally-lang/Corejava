package com.Arrayinterview;

public class Arrayszeroesatend {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 0, 4, 5, 0, 7, 0, 9 };
		int index = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				arr[index] = arr[i]; //arr[0]=arr[0]  index ++ here  index 6  will store  arr.length is 9 
				index++;
			}

		}

		while (index < arr.length) {
			arr[index] = 0; // which number give that empty thre  index will  store
			index++;

		}
		for (int a : arr) {
			System.out.print(a + " ");
		}


	
	}
	

}
