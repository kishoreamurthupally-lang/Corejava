package com.Arrayinterview;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class HashsetRepeatedElementPrint {
	
    public static void main(String[] args) {

     List<Integer> l=new ArrayList<>();
     l.add(10);
     l.add(20);
     l.add(30);
     l.add(10);
     l.add(20);
     l.add(40);
     l.add(50);
     l.add(40);
     l.add(40);
     l.add(40);


        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();


        System.out.println("Repeated element");

        for (int num : l) {
            if (!set.add(num)) {   /// add method return false element already exist
               duplicates.add(num);
               
            }
        }
        
        for(int i:duplicates) {
        	System.out.println(i);
        }
    }
}
