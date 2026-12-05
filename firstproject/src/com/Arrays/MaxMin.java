package com.Arrays;

public class MaxMin {
	
	public static void main(String[] args) {
		int [] array= {1,1,1,3,4,5,5,9,8,9,};
//		int count=0;
//		int count1=0;
		int max=Integer.MIN_VALUE;
		int min=Integer.MAX_VALUE;
		int minCount=0;
		int maxCount=0;
		for(int i=0; i<array.length; i++) {
			if(array[i]>max) {
				max=array[i];
				maxCount=0;
				
			}
			if(array[i]<min) {
				min=array[i];
				minCount=0;
				
			}
			if(array[i]==max) {
				maxCount++;
			}

			if(array[i]==min) {
				minCount++;
			}

		}
		
       System.out.println("max:"  +max);
       System.out.println("maxcount:" +maxCount);
       System.out.println("max:"  +min);
       System.out.println("mincount:" +minCount);
	}

}
