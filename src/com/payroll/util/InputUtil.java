package com.payroll.util;

import java.util.Scanner;

public class InputUtil {

    private static final Scanner sc = new Scanner(System.in);

    
    public static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.nextLine();
        }
        int val = sc.nextInt();
        sc.nextLine(); 
        return val;
    }

    
    public static String readString(String text) {
        System.out.print(text);
        return sc.nextLine().trim();
    }

    public static void close() {
        sc.close();
    }
}