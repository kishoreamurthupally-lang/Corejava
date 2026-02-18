package com.Arrayinterview;

public class ProgrammingRepeatedwords {
   
	public static void main(String[] args) {

        String s = "Programming";

        System.out.println("Repeated characters:");

        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j < s.length(); j++) {

                if (s.charAt(i) == s.charAt(j)) {
                    System.out.println(s.charAt(i));
                    break;
                }
            }
        }
    }
}
