package com.Arrays2;

public class Selectionsort {

	public static void main(String[] args) {

		int[] arr = {53,67, 77,20,23,10 };
		
		int temp=0;
		
		for(int i=0; i<arr.length ; i++) {
			int min=i;
			for(int j=i+1; j<arr.length ; j++) {
				if(arr[j]<arr[min]) {
					min=j;
				}
			}
			
			temp=arr[i]; //  0 means 40 give temp  i is emmpty
			arr[i]=arr[min];
			arr[min]=temp;
		}
		
		for(int a: arr) {
			System.out.println(a + " ");
		}
	}

}
//
//Initial array → {53, 67, 77, 20, 23, 10}
//
//▶️ First outer loop (i = 0)
//
//min = 0 → value = 53
//Inner loop runs j = 1 to 5
//
//Compare arr[1]=67 < 53 ❌
//
//Compare arr[2]=77 < 53 ❌
//
//Compare arr[3]=20 < 53 ✅ → min = 3
//
//Compare arr[4]=23 < 20 ❌
//
//Compare arr[5]=10 < 20 ✅ → min = 5
//
//👉 smallest element is at index 5 (value 10)
//Swap arr[0] and arr[5]
//Array becomes → {10, 67, 77, 20, 23, 53}
//
//▶️ Second outer loop (i = 1)
//
//min = 1 → value = 67
//Inner loop runs j = 2 to 5
//
//Compare arr[2]=77 < 67 ❌
//
//Compare arr[3]=20 < 67 ✅ → min = 3
//
//Compare arr[4]=23 < 20 ❌
//
//Compare arr[5]=53 < 20 ❌
//👉 smallest is arr[3] = 20
//Swap arr[1] and arr[3]
//Array becomes → {10, 20, 77, 67, 23, 53}
//
//▶️ Third outer loop (i = 2)
//
//min = 2 → value = 77
//Inner loop j = 3 → 5
//
//Compare arr[3]=67 < 77 ✅ → min = 3
//
//Compare arr[4]=23 < 67 ✅ → min = 4
//
//Compare arr[5]=53 < 23 ❌
//Swap arr[2] and arr[4]
//Array → {10, 20, 23, 67, 77, 53}
