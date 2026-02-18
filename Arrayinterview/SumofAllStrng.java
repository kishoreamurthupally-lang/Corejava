package com.Arrayinterview;

public class SumofAllStrng {

	public static void main(String[] args) {
      String str="a2bx3cx100";
      String[] number=str.split("\\D");//"" "2" "3" "1" "0" 0
      int sum=0;
      for(String nums:number) {
    	 if(!nums.isEmpty()) {
    		 sum=sum+Integer.parseInt(nums);
    	 }
    		 
      }
      System.out.println(sum);
    	  
		
	}

}
