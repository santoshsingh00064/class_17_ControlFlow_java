package com.practice.java;

public class ZomatoDiscount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Total amount of the order
		long amount = 10000;

		if (amount > 8000) {
			System.out.println("Discount Applied: 15%");
		} else if (amount > 11000) {
			System.out.println("Discount Applied: 20%");
		} else if (amount > 15000) {
			System.out.println("Discount Applied: 25%");
		} else {
			System.out.println("No Available Discount:");
		}
	}

}
