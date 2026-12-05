package com.Arrays;

public class Duplicates {

	public static void main(String[] args) {
		int [] arr1= {1,8,5,2,1,2,2,2,9,6};
				for(int i=0; i<arr1.length ; i++) {
					boolean alreadprinted=false;
					boolean isDuplicate=false;
					
					for(int k=0; k<i; k++) {
						if(arr1[i]==arr1[k]) {
							alreadprinted=true;//print
							break;
						}
					}
			if(alreadprinted ) {
				continue;
			}
			
			
			for(int j=i+1;j<arr1.length; j++) {//dup
				if(arr1[i]==arr1[j]) {
					isDuplicate=true;
					break;
				}
				
			}
			if( isDuplicate) {
				System.out.println(arr1[i]);
			}
		}
		
	}

}
