package com.Arrays;

// 1:  what is ouput of numbers
// 2: while creating array  how much size you give index size
public class Arraydemo2 {

	public static void main(String[] args) {

		int[] numbers=new int[  101];  //you give size maximum your interger numbers
	
		//2147483647  you cannot give this much size because you have less memory
///		Exception in thread "main" java.lang.OutOfMemoryError: Requested array size exceeds VM limit
///		at com.Arrays.Arraydemo2.main(Arraydemo2.java:9)

	//3:	// [-100]
//		Exception in thread "main" java.lang.NegativeArraySizeException: -101
//		at com.Arrays.Arraydemo2.main(Arraydemo2.java:9)
	
	// 4:	// size [0]   does not give 
		
//		Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0
//		at com.Arrays.Arraydemo2.main(Arraydemo2.java:19)

//		
		numbers[0]=101;//I@2b2fa4f7 
		
		System.out.println(numbers);//[I@2b2fa4f7 address of object
		
	}

}
