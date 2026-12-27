package com.practice.java;

public class CalculateTemperature {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int temp = 14;

		if (temp <= 15) {
			System.out.println("Temperature is very cool:" +temp);
		} else if (temp <= 25) {
			System.out.println("Temperature is some hot and feel summer:" + temp);
		} else if (temp <= 30) {
			System.out.println("Temperature is very Hot:" + temp);
		} else {
			System.out.println("Temperature is not exist:" + temp);
		}

	}

}
