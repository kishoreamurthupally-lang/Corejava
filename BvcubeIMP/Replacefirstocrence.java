package com.BvcubeIMP;

public class Replacefirstocrence {

    public static void main(String[] args) {

        String st = "EDUCATION";  
        StringBuilder result = new StringBuilder();

        for (char ch : st.toCharArray()) {

            switch (ch) {
                case 'E':
                    result.append('o');
                    break;
                case 'U':
                    result.append('i');
                    break;
                case 'I':
                    result.append('u');
                    break;
                default:
                    result.append(Character.toLowerCase(ch));
            }
        }

        System.out.println(result);
    }
}
