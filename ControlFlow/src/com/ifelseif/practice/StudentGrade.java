package com.ifelseif.practice;

public class StudentGrade {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int marks = Integer.parseInt(args[0]);

		if (marks >= 90) {
			System.out.println("Grade A:" + marks);
		} else if (marks >= 75) {
			System.out.println("Grade B:" + marks);
		} else if (marks >= 60) {
			System.out.println("Grade C:" + marks);
		} else if (marks >= 33) {
			System.out.println("Grade D:" + marks);
		} else {
			System.out.println("Fail:" + marks);
		}
	}

}
