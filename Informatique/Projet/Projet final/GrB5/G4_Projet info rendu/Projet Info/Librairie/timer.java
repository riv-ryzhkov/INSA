

/*
 * Timer.java
 * 
 * Copyright 2024 raqui <raqui@LUCIE>
 * 
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,
 * MA 02110-1301, USA.
 * 
 * 
 */
package Librairie;

public class timer {
	
	public static void lancerTimer(int secondes, Runnable finTimer) {
        new Thread(() -> {
            try {
                for (int i = secondes; i >= 0; i--) {
                   
                    Thread.sleep(1000);
                }
                System.out.println("Temps Ã©coulÃ©");
                if (finTimer != null) {
                    finTimer.run();
                }
            } catch (InterruptedException e) {
                System.out.println("Interruption du timer");
            }
        }).start();
    }

}
