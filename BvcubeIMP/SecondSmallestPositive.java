package com.BvcubeIMP;
import java.util.*;

public class SecondSmallestPositive {

    public static void main(String[] args) {
        int[] a = {2, 5, 3, 1, -1, 4, 8};
        int n = 2;
        

        /// TreeSet removes duplicates and keeps sorted order
        /// negative numbers set lo add  avav
        ///n-th smallest/largest easy ga dorukuthundi
      
        Set<Integer> set= new TreeSet<Integer>();
        
        for(int num:a) {     // {1,2,3,4,5} This is Treset  do
        	
        	if(num>0) {
        		set.add(num);
        	}
        	
        }        
        
        
        int count=0;
        //In treeset sort order our loop execution{used to iterate  over a elements}
        for(int num:set) {
        	
        	count++;
        	if(count==n)
        	 {
        		
        		System.out.println(num);
        		break;
        	}
        }
}}