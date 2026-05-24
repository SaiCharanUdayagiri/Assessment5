package com.learn.Assessment5;
import java.util.Scanner;

public class UsernameGenerator {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter name:");
        String name = sc.nextLine();
 
        String[] part = name.split("\\s+");
 
        String user = part[0].toLowerCase() + "." +
                      part[part.length - 1].toLowerCase();
 
        System.out.println("Generated username:");
        System.out.println(user);
 
        sc.close();
    }
}
 
