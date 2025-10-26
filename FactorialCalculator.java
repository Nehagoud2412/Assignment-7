package com.codegnan.assignment7;

import java.util.Scanner;

public class FactorialCalculator {
    public static void main(String[] args) {
        // Create Scanner object to take input from the user
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user to enter a number
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        // Calculate factorial using a loop
        long factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        
        // Print the factorial result
        System.out.println(factorial);
        
        scanner.close();
    }
}
