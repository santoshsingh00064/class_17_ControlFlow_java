package com.ifelseif.practice;

public class ElectricityBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int units = 150;
		int bill;

		if (units <= 100) {
			bill = units * 2;
		} else if (units <= 200) {
			bill = units * 3;
		} else {
			bill = units * 5;
		}
		System.out.println("Total Bill:" + bill);
	}

}
