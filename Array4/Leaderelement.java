package com.Array4;

public class Leaderelement {

	public static void main(String[] args) {

		int arr[]= {1,13,1,15,14,13,18,17};
		
		for(int i=0;i<arr.length;i++) {
			boolean status=true;
			for(int j=i+1;j<arr.length;j++) {  //1<13   false  noo need next num 
				if(arr[i]<arr[j]) {
					status=false;
					
				}
			}
			
			if(status) {
				System.out.println(arr[i]);
				
				
			}
		}
	}

}
