
package com.Arrays2;



public class Threedimentionarray {

	public static void main(String[] args) {

		int [][][]  arr =new int [3][2][2];
		
		System.out.println(arr);
		System.out.println(arr.length);  //3 
		System.out.println(arr[0].length);
		System.out.println(arr[1].length);
		System.out.println(arr[2].length);


		//[012] [01] [01]
		
		
		// Assign values to each element
        arr[0][0][0] = 10;
        arr[0][0][1] = 20;
        arr[0][1][0] = 30;
        arr[0][1][1] = 40;

        arr[1][0][0] = 50;
        arr[1][0][1] = 60;
        arr[1][1][0] = 70;
        arr[1][1][1] = 80;

        arr[2][0][0] = 90;
        arr[2][0][1] = 100;
        arr[2][1][0] = 110;
        arr[2][1][1] = 120;
		
		for(int i=0; i<arr.length;i++) {
			for(int j=0; j<arr[i].length;j++) {
				for( int k=0; k<arr[i][j].length;k++) {
					System.out.println( arr[i][j][k]+ " ");
				}
	            System.out.println();

			}

			System.out.println();
		}

		

		
				}

}
