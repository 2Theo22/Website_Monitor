

package com.uas.project.user;

import java.util.Scanner;


public final class ConsoleInput {
    private static final Scanner INPUT = new Scanner(System.in);

    private ConsoleInput() {}

    public static String readLine(String prompt){
        System.out.print(prompt);
        return INPUT.nextLine().trim();
    }

    public static int readInt(String prompt){
        while(true){
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a number");
            }
        }
    }

    public static int readFrequency(String prompt){
        while(true){
            int value = readInt(prompt);
            if(value >= 5){
                return value;
            }
            System.out.println("Error: minimum is 5 seconds");
        }
    }
}
