package com.practice.java;

public class AmazonDiscount {

	public static void main(String[] args) {

		// Example : The total amount of the order
		double orderAmount = 8500.0;

		if (orderAmount >= 10000) {
			System.out.println("Discount Applied: 20%");
		} else if (orderAmount >= 5000) {
			System.out.println("Discount Applied: 15%");
		} else if (orderAmount >= 2000) {
			System.out.println("Discount Applied: 10%");
		} else {
			System.out.println("Discount No available:");
		}
	}

}
