package com.codegnan.assignment7;
 
import java.util.Scanner;
 
public class SumofDigits {
	public static void main(String[] args) {
		//Create Scanner object to take input from the user
		Scanner sc = new Scanner(System.in);
		//Prompt user to enter a transaction ID as a number
		System.out.println("Enter transaction ID: ");
		int transactionID = sc.nextInt();
		//Calculate the sum of digits
		int sum = 0;
		int number = transactionID;
		while (number > 0) {
			sum += number % 10; //Add last digit
			number /= 10; // remove last digit
			}
// Print the sum of digits 
		System.out.println(sum);
		sc.close();
	}

}
