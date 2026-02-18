package com.Arrays2;

public class Roundmarks {

	public static void main(String[] args) {

		int [] marks = {78,83 ,92,74,97};
		
		int sum=0;
		for(int i=0; i<marks.length;i++) {
			int firstdigit=marks[i]%10; // 78%10=8 
			
			if(firstdigit>5) {
				marks[i]=marks[i]+(10-firstdigit); //> 78+ (10-8)=78+2=80 ,,97 +(10-7)=97+3=100
			}else {
				marks[i]=marks[i]-firstdigit;//< 83-3=80,92 -2=90,74-4=70
			}
			System.out.print(marks[i]+" ");
			sum+=marks[i];
		}
		
		double average=(double)sum/marks.length;
		System.out.println( "sum of marks :"+sum);
		System.out.println("average of marks :"+average);
				}

}
