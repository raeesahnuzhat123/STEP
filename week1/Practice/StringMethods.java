package week1.Practice;

import java.util.Scanner;

public class StringMethods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Full name: ");
        String fullName = sc.nextLine();

        System.out.print("Favorite language: ");
        String lang = sc.nextLine();

        System.out.print("Sentence about your programming experience: ");
        String exp = sc.nextLine();

        // Split name
        String[] parts = fullName.trim().split(" ");
        String first = parts[0];
        String last = (parts.length > 1) ? parts[parts.length - 1] : "";

        // Count characters (excluding spaces)
        int count = exp.replace(" ", "").length();

        // Summary
        System.out.println("\n--- Summary ---");
        System.out.println("First Name: " + first);
        System.out.println("Last Name: " + last);
        System.out.println("Language (uppercase): " + lang.toUpperCase());
        System.out.println("Sentence character count: " + count);

        sc.close();
    }
}
