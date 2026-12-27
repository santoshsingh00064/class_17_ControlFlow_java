package com.voting;

public class VotingApp {

	public static void doApply(int age) {
		if (age >= 18) {
			System.out.println("You are eligible for vote:");
		} else {
			System.out.println("You are not eligible for vote:");
		}
	}
}
