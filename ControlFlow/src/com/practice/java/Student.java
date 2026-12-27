package com.practice.java;

public class Student {

	public static void main(String[] args) {

		int marks = Integer.parseInt(args[0]);
		{
			if (marks >= 90) {
				System.out.println("You are eligible for Admission:" + marks);
			} else if (marks >= 80) {
				System.out.println("You can apply for admission:" + marks);
			} else if (marks >= 70) {
				System.out.println("You can't apply any admission:" + marks);
			} else {
				System.out.println("You are failed and not apply and college for admission");
			}
		}
	}

}
