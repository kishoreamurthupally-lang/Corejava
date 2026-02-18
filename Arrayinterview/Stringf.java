package com.Arrayinterview;

import java.util.Arrays;

public class Stringf {

	public static void main(String[] args) {


		String  s="13131";
		
		String reduced = s.replaceFirst("1", "");
		
		char []arr= reduced.toCharArray();
		
		
        Arrays.sort(arr);
        
        StringBuilder sb = new StringBuilder();
        for (int i = arr.length - 1; i >= 0; i--) {
            sb.append(arr[i]);
        }
        
        System.out.println(sb.toString());

	}
	
	
//	"13131"
//	   ↓ remove first '1'
//	"3131"
//	   ↓ toCharArray()
//	[3,1,3,1]
//	   ↓ Arrays.sort()
//	[1,1,3,3]
//	   ↓ reverse + append
//	"3131"


}
