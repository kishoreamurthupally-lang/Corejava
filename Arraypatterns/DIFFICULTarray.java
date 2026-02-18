package com.Arraypatterns;


public class DIFFICULTarray {

	public static void main(String[] args) {

   int[][][] arr= {{{1,2,3},{4,5,6},{7,8,9},{10,11,12},{17,51,162}},
		   {{1,2,3},{4,5,6},{7,8,9}},
		   {{1,2,3},{4,5,6},{7,8,9}}};
   
   for(int i=0;i<arr.length;i++) {
	   for(int j=0;j<arr[i].length;j++) {
		   for(int k=0;k<arr[i][j].length;k++) {
			   
			   System.out.print(arr[i][j][k]+" ");
		   }
		   System.out.println();
		   }
		  System.out.println(); 
	   }
   }
		
		
		
	}


//    0  1  2
///0  1  2   3
///1  4  5   6
///2  7  8   9
///3  10,11, 12
///4  17,51, 162


