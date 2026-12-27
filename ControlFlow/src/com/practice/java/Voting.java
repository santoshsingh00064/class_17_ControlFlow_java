package com.practice.java;

public class Voting {
	public void doApply(int age) {

		if (age >= 18) {
			System.out.println("He is Adult for vote:" + age);
		} else {
			System.err.println("He will not eligible for vote:" + age);
		}
	}
}
