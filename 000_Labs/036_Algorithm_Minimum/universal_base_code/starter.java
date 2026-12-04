/*
 *	Author: Terence Jung
 *  Date: 11/14/2026
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();

		Random rand = new Random();
		int size = rand.nextInt(150)+51;
		int[] numbers = new int[size];
		for (int i = 0; i<size; i++) {
            numbers[i] = rand.nextInt(100)+ 1;
        }
		
		int min = numbers[0];
        int max = numbers[0];
        int sum = 0;

		for (int i = 0; i<size; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
            if (numbers[i] > max) {
                max = numbers[i];
            }
            sum += numbers[i];
        }

		double average = (double) sum / size;
		System.out.println("There are " + size + " elements inthe array.");
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
        System.out.println("Average: " + average);

		
	}
}
