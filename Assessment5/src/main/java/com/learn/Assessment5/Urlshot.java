package com.learn.Assessment5;

import java.util.Scanner;

public class Urlshot {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter URL:");
        String url = sc.nextLine();
 
        String slug = url.toLowerCase();
 
        slug = slug.replaceAll("[^a-z0-9\\s]", "");
 
        slug = slug.trim().replaceAll("\\s+", "-");
 
        System.out.println("URL Slug:");
        System.out.println(slug);
 
        sc.close();
    }
}
 