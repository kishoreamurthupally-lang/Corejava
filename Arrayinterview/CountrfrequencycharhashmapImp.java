package com.Arrayinterview;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.Map.Entry;

//👉 Count frequency of characters in a string using HashMap
public class CountrfrequencycharhashmapImp {

    public static void main(String[] args) {

        Map<Character, Integer> m = new HashMap<>();  // linkedhashma means   ela yichamo alane saame coem b , a ,n

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");

        String s = sc.next();  

        char[] ch = s.toCharArray();

        for (char h : ch) {

            if (m.containsKey(h)) {
                m.put(h, m.get(h) + 1);   // increase count
            } else {
                m.put(h, 1);             // first time
            }
        }
        
        
        Set<Entry<Character, Integer>> entries = m.entrySet();

        for (Entry<Character, Integer> e : entries) {
            System.out.println(e.getKey() + " *** " + e.getValue());
       
    }

        System.out.println(m);
    }
}
