package com.BvcubeIMP;

public class Findmejorityelement {

	public static void main(String[] args) {
// Elements appears morethan n/2 times

		int arr[]= {3,3,4,3,3,5};  // out 3
		
		int candidate=arr[0];
		int count=0;
		
		for(int i=1; i<arr.length;i++) {
			
			if(arr[i]==candidate) {
				
				count++;
			}else {
				count--;
			}
			
			
			if(count==0) {
				
				candidate=arr[i];
				
				count=1;
			}

		}
        System.out.println("candidate Element: " + candidate);

	}

}
