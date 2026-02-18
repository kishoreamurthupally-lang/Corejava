package com.Arraypatterns;

public class ARRAYPYramidcentre {

	public static void main(String[] args) {

		int arr[]= {1,2,3,4,5};
		for (int i = 0; i < arr.length; i++) {

		   	 for (int s = arr.length - i; s > 0; s--) {  //5-0 5 spaces 
		       System.out.print(" ");
		    }
		   	 
//			    for (int j = 0; j <= arr.length; j++) {
//                      System.out.print(" ");
			  //  }
		   	

		    for (int j = 0; j <= i; j++) {
		        System.out.print(arr[j] + " ");
		    }

		    System.out.println();
		}


}
}
