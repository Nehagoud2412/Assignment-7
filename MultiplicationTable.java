package com.codegnan.assignment7;

import java.util.Scanner;

public class MultiplicationTable {
 public static void main(String[] args) {
		// Create Scanner object to take input from the user
	 Scanner sc = new Scanner(System.in);
			 //Prompt user to enter a number
	 System.out.println("Enter a number: ");
	 int number = sc.nextInt();
	 //Print multiplication table up to 10
	 for (int i=1; i<=10; i++) {
		 System.out.println(number + " x " + i + " = " + (number * i));
	 }
 sc.close();
	 }
	 

	}


