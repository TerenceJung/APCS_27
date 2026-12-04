/*
 *	Author:  Terence Jung
 *  Date: 11/14/2026
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class BaseClass {
	int example = 0;

	public BaseClass() {
		String[] lyrics = new String[10];
		
		lyrics[0] = "Don't want you in my bloodline, yuh";
        lyrics[1] = "Just wanna have a good time, yuh";
        lyrics[2] = "Ain't no need to apologize, no";
        lyrics[3] = "But you gon' have to let this sh*t go";
        lyrics[4] = "Don't want you in my bloodline, yuh";
        lyrics[5] = "Not tryna make you all mine, yuh";
        lyrics[6] = "Ain't no need to apologize, no";
        lyrics[7] = "But you gon' have to let this sh*t go, yeah";
        lyrics[8] = "Yeah-eh-eh";
        lyrics[9] = "Yeah-eh";

		for (int i = 0; i < lyrics.length; i++) {
            System.out.println(lyrics[i]);
		}
	}

}

