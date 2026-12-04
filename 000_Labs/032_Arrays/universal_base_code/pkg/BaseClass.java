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
		int[] number = new int[10];
		for (int i = 0; i < number.length; i++) {
            number[i] = 9 - i;
        }
		for (int i = 0; i < number.length; i++) {
            System.out.println(number[i]);
        }
	}

}

