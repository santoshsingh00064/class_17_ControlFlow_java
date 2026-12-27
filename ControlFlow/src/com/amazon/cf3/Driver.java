package com.amazon.cf3;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int price = Integer.parseInt(args[0]);

		AmazonDiscount discount = new AmazonDiscount();
		int finalAmount = discount.doApply(price);

		System.out.println("Fare:" + price + "and after discount" + finalAmount);

	}

}
