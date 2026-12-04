/*
 *	Author: Terence Jung
 *  Date: 11/14/2026
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class BaseClass {
	int example = 0;

	public BaseClass() {
		int[] numbers = new int[1000];
        Random rand = new Random();

		for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(100);
        }
		//ughh
		int i = 0;
        while (i < numbers.length) {
            System.out.println(numbers[i]);
            i++;
        }
	}

}

