package com.practice.java;

public class PositiveNumberCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int number = 12;

		// call the method to check if the number is positive
		checkPositive(number);
	}

	// Function to check if a number is positive
	private static void checkPositive(int number) {
		if (number > 0) {
			System.out.println("The number is Positive:" + number);
		} else {
			System.out.println("The number is Negative:" + number);
		}
	}

}
