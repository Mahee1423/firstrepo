package com.Arrays;

public class Multiply2D {

	public static void main(String[] args) {
	
		int [][]arr1= {{1,2},{3,4}};
		int [][]arr2={{5,6},{7,8}};
		int [][] arr3= new int [arr1.length][arr2[0].length];
		
		for(int i=0; i<arr1.length; i++) {
		for(int j=0;j<arr2.length; j++) {
		for(int k=0; k<arr3.length; k++) {
				arr3[i][j]=arr1[i][k]*arr2[k][j];
			
			
		}
			
		}
	}
		for(int[] a1:arr3) {
			for(int a2:a1) {
				System.out.print(a2);
			}
			System.out.println();
		}

	}}
