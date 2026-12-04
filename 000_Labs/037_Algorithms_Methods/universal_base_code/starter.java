/*
 *	Author: Terence Jung
 *  Date: 11/15/2026
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();

		int[] arr = new int[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] =  (int)(Math.random()*100)+ 1; 
        }

		test.toStringArray(arr);
		int max = test.getArrayMax(arr);
        int min = test.getArrayMin(arr);
        int avg = test.getArrayAverage(arr);

		System.out.println("The maximum of 100 random numbers is: " + max);
        System.out.println("The minumum of 100 random numbers is: " + min);  
        System.out.println("The average of 100 random numbers is: " + avg);

	}
}
