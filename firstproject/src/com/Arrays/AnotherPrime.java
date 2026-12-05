package com.Arrays;

public class AnotherPrime {

	
	    public static void main(String[] args) {

	        int num = 2334567;

	        // Count total digits
	        int temp1 = num;
	        int totalDigits = 0;

	        while (temp1 > 0) {
	            totalDigits++;
	            temp1 = temp1 / 10;
	        }

	        int size = 1;

	        // Run from 1 digit to n digits
	        while (size <= totalDigits) {

	            int temp = num;

	            int divisor = 1;
	            int j = 1;

	            // Create divisor like 10,100,1000...
	            while (j <= size) {
	                divisor = divisor * 10;
	                j++;
	            }

	            System.out.println("\n" + size + "-Digit Numbers:");

	            while (temp >= divisor / 10) {

	                int value = temp % divisor;

	                int i = 1;
	                int count = 0;

	                // Prime check
	                while (i <= value) {

	                    if (value % i == 0) {
	                        count++;
	                    }

	                    i++;
	                }

	                if (count == 2) {
	                    System.out.println(value + " is Prime");
	                } else {
	                    System.out.println(value + " is Not Prime");
	                }

	                temp = temp / 10;
	            }

	            size++;
	        }
	    }
	
	}


