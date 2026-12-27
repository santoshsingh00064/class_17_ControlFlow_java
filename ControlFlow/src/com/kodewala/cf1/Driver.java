package com.kodewala.cf1;

public class Driver {

	public static void main(String[] args) {

		int price = Integer.parseInt(args[0]);

		Discount discount = new Discount();
		int finalAmount = discount.applyDiscount(price);
		System.out.println("Print final Amount:" + finalAmount);
	}

}
