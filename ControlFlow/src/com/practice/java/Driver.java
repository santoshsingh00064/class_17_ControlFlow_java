package com.practice.java;

public class Driver {

	public static void main(String[] args) {

		int age = Integer.parseInt(args[0]);

		Voting vote = new Voting();
		vote.doApply(age);
	}

}
