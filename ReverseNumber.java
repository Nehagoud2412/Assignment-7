package com.codegnan.assignment7;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        // Create Scanner object for input
        Scanner scanner = new Scanner(System.in);

        // Prompt user to enter a number
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int reversed = 0;
        int original = number;

        // Reverse the number
        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        // Print the reversed number
        System.out.println(reversed);

        scanner.close();
    }
}
