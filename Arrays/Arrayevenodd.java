package com.Arrays;

public class Arrayevenodd {

	public static void main(String[] args) {

		int []evenodd= {10, 23, 45, 66, 78, 91, 100};
		
        System.out.println("Even Numbers:");

        for( int i=0; i<evenodd.length;i++) {
        	
        	if( evenodd [i] %2==0) {
            	System.out.println(evenodd[i]);

        	}
        }
		
        System.out.println("odd numbers");
        
     for( int i=0; i<evenodd.length;i++) {
        	
        	if( evenodd [i] %2 != 0) {
            	System.out.println(evenodd[i]);

        	}
        }
	}

}
