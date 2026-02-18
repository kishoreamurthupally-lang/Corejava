package com.Array4;

public class Missingelement {

    public static void main(String[] args) {

        int arr[] = {1, 2, 4, 9};  // missing 3,5,6,7,8

        System.out.println("Missing numbers:");
        for (int i = 1; i < arr[arr.length-1]; i++) {   
            boolean found = false;

            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println(i);
            }
        }
    }
}

//i=3
//arr[0] = 1  → 1 == 3 ? ❌
//arr[1] = 2  → 2 == 3 ? ❌
//arr[2] = 4  → 4 == 3 ? ❌
//arr[3] = 9  → 9 == 3 ? ❌
//		
//		
//		
/// 	But when i = 4:  no 4 iscome   becuase 1 equals
//
//			arr[0] = 1 → 1 == 4 ? ❌
//			arr[1] = 2 → 2 == 4 ? ❌
//			arr[2] = 4 → 4 == 4 ? ✅ TRUE!
