package com.Arrays;

public class PrimeFind {

		    public static void main(String[] args) {

		        int num = 2334567;

		        // First while loop -> take each digit
		        while (num > 0) {

		            int digit = num % 10;
		            int i = 1;
		            int count = 0;

		            // Second while loop -> check prime
		            while (i <= digit) {

		                if (digit % i == 0) {
		                    count++;
		                }

		                i++;
		            }

		            if (count == 2) {
		                System.out.println(digit + " is Prime");
		            } else {
		                System.out.println(digit + " is Not Prime");
		            }

		            num = num / 10;
		        }
		    }
		
	}