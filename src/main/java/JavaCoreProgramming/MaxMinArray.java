package JavaCoreProgramming;

import java.util.Scanner;

public class MaxMinArray {

    public static void main(String[] args) {
/*
        int a[] = {50, 30, 100, 80, 25};

        int max = a[0];
        int min = a[0];

        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
            if (a[i] < min) {
                min = a[i];
            }
        }

        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
        */
    	


    	        Scanner sc = new Scanner(System.in);

    	        // Ask for array size
    	        System.out.print("Enter number of elements: ");
    	        int n = sc.nextInt();

    	        //if (n <= 0) {
    	          //  System.out.println("Array size must be greater than 0");
    	          //  return;
    	        //}

    	        int[] a = new int[n];

    	        // Take array input
    	       // System.out.println("Enter " + n + " elements:");
    	        for (int i = 0; i < n; i++) {
    	            a[i] = sc.nextInt();
    	        }

    	        int max = a[0];
    	        int min = a[0];

    	        // Find max and min
    	        for (int i = 1; i < a.length; i++) {
    	            if (a[i] > max) {
    	                max = a[i];
    	            }
    	            if (a[i] < min) {
    	                min = a[i];
    	            }
    	        }

    	        // Output result
    	        System.out.println("Maximum: " + max);
    	        System.out.println("Minimum: " + min);

    	        sc.close();
    	    }
    	


    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    	
    }


    	
    	