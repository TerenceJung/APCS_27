/*
 *	Author: Terence Jung
 *  Date: 11/15/2026
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Warrior[] warriors = new Warrior[100];
        Wizard[] wizards = new Wizard[100];

        for (int i = 0; i < 100; i++) {
            warriors[i] = new Warrior();
            wizards[i] = new Wizard();
        }

        int war = 0;
        int wiz = 0;
        while (war < 100 && wiz < 100) {
            while (war < 100 && warriors[war].isDead()) {
                war++;
            }
            while (wiz < 100 && war < 100 && wizards[wiz].isDead()) {
                wiz++;
            }
            if (war >= 100 || wiz >= 100) {
                break;
            }
            wizards[wiz].attack(warriors[war]);

            if (!warriors[war].isDead()) {
                warriors[war].attack(wizards[wiz]);
            }
        }

        int warRemain = 0;
        int wizRemain = 0;
        for (int i = 0; i < 100; i++) {
            if (!warriors[i].isDead()) {
                warRemain++;
            }

            if (!wizards[i].isDead()) {
                wizRemain++;
            }
        }

		//winnersss
        if (warRemain == 0) {
            System.out.println("Wizards wonwith " + wizRemain + " left in their army.");
        }
        else {
            System.out.println("Warriors won with " + warRemain + " left in their army.");
        }
	}
}
