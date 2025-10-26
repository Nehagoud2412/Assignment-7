package com.codegnan.assignment7;

import java.util.Scanner;

public class SumEvenOdd {
    public static void main(String[] args) {
        // Create Scanner object for input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user to enter the limit
        System.out.print("Enter the limit: ");
        int n = scanner.nextInt();
        
        int sumEven = 0;
        int sumOdd = 0;
        
        // Calculate sums of even and odd numbers up to n
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                sumEven += i;
            } else {
                sumOdd += i;
            }
        }
        
        // Display the results
        System.out.println("Sum of Even Numbers: " + sumEven);
        System.out.println("Sum of Odd Numbers: " + sumOdd);
        
        scanner.close();
    }
}
