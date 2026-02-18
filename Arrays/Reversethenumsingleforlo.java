package com.Arrays;

public class Reversethenumsingleforlo {

	public static void main(String[] args) {

       int n=123,sum=0;
		for(;n>0;sum=sum*10+n%10,n/=10);
		System.out.println(sum);
	}

}
