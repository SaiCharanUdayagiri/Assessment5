package com.learn.Assessment5;

import java.util.Scanner;

public class PasswordStrength {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter name:");
        String name = sc.nextLine();
 
        System.out.println("Enter password:");
        String password = sc.nextLine();
 
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
 
        if (password.length() >= 8) {
 
            for (int i = 0; i < password.length(); i++) {
 
                char ch = password.charAt(i);
 
                if (Character.isUpperCase(ch)) {
                    hasUpper = true;
                } else if (Character.isLowerCase(ch)) {
                    hasLower = true;
                } else if (Character.isDigit(ch)) {
                    hasDigit = true;
                } else {
                    hasSpecial = true;
                }
            }
 
            if (hasUpper && hasLower && hasDigit && hasSpecial) {
                System.out.println("Password is strong");
            } else {
                System.out.println("Password is weak");
            }
 
        } else {
            System.out.println("Password is weak");
        }
 
        sc.close();
    }
}
 