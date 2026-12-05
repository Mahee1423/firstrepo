package com.practiceArrays;

public class SecMin {

	public static void main(String[] args) {
	int [] arr= {9,8,3,10}	;
	 int smallest=Integer.MAX_VALUE;
	 int secSmallest=Integer.MAX_VALUE;
	 
	 for(int i=0;i<arr.length;i++) {
		 if(arr[i]<smallest) {
			 smallest=arr[i];
		 }
		 else if(arr[i]<secSmallest && arr[i]>smallest) {
    		  secSmallest=arr[i];
    	  }
	 }
      System.out.println("smallest"+smallest);
      System.out.println("secSmallest"+secSmallest);
	}

}
