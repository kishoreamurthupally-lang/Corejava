package com.BvcubeIMP;

///String permutations
public class abc {

	public static void main(String[] args) {


		String inut="abc";
		
		permute(inut,"");
	}
	
	
	

	private static void permute(String str, String result) {

		if(str.length()==0) {
			
			System.out.println(result);
			
		}
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			
			String remaningString=str.substring(0,i)+str.substring(i+1);
			permute(remaningString, result+ch);
			
		}
		
	}

}
