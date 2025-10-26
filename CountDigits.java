package com.codegnan.assignment7;

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        // Create Scanner object to take input from the user
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user to enter the PIN
        System.out.print("Enter PIN: ");
        int pin = scanner.nextInt();
        
        // Count the number of digits
        int count = 0;
        int number = pin;
        if (number == 0) {
            count = 1;  // Handle case where PIN is 0
        } else {
            while (number != 0) {
                number /= 10;
                count++;
            }
        }
        
        // Print the digit count
        System.out.println(count);
        
        scanner.close();
    }
}

