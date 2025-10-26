package com.codegnan.assignment7;

import java.util.Scanner;

public class AmstrongNumber {
    public static void main(String[] args) {
        // Create Scanner object for input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user to enter a number
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        int originalNumber = number;
        int sum = 0;
        int digits = String.valueOf(number).length();
        
        // Calculate the sum of each digit raised to the power of digits count
        while (number > 0) {
            int digit = number % 10;
            sum += Math.pow(digit, digits);
            number /= 10;
        }
        
        // Check if sum equals the original number
        if (sum == originalNumber) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
        
        scanner.close();
    }
}
