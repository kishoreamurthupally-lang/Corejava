package com.Arrays2;

public class Boolesort2 {

	public static void main(String[] args) {

		int [] arr = {15, 16, 6, 8, 5};
		
		int temp=0;
		
		System.out.println("before sorting");
		for(int num:arr) {
			System.out.print(num + " ");
		}
		
      for(int i=0; i<arr.length; i++) {
    	  for(int j=0; j<arr.length  -1 -i ; j++) {  // idont want check last dig {-1 -i]  4 we check 3i //remove -i  diifer output  
  			if(arr[j]>arr[j+1]) { // we take arr[i]  >asc   <dsc
  				temp=arr[j];
  				arr[j]=arr[j+1];
  				arr[j+1]=temp;
  			}
  		}
    	  
		}
      
		
		System.out.println();
		System.out.println("after sorting");
		for(int num:arr) {
			System.out.print(num + " ");
		}
		
	}
	

}
