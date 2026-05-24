package com.learn.Assessment5;

import java.util.Scanner;

public class CreditMask {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter card number:");
        String card = sc.nextLine();
 
        int length = card.length();
 
        String last = card.substring(length - 4);
 
        String mask = card.substring(0, length - 4)
                          .replaceAll("[0-9]", "*");
 
        String masked = mask + last;
 
        System.out.println("Masked card:");
        System.out.println(masked);
 
        sc.close();
    }
}
 
