package com.learn.Assessment5;

import java.util.Scanner;

public class EmailValidator {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter email:");
        String email = sc.nextLine();
 
        if (email.contains("@") && email.contains(".com")) {
            System.out.println("Email is valid");
        } else {
            System.out.println("Email is not valid");
        }
 
        sc.close();
    }
}
 
