package com.ifelseif.practice;

public class GradeCalculate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int marks = 85;

		if (marks >= 90) {
			System.out.println("Grade A+:" + marks);
		} else if (marks >= 80) {
			System.out.println("Grade A:" + marks);
		} else if (marks >= 70) {
			System.out.println("Grade B:" + marks);
		} else if (marks >= 60) {
			System.out.println("Grade C:" + marks);
		} else if (marks >= 33) {
			System.out.println("Pass:" + marks);
		} else {
			System.out.println("Fail:" + marks);
		}
	}

}
