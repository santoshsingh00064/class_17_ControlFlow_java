package com.amazon.cf3;

public class AmazonDiscount {
	public int doApply(int amount) {
		int finalPrice = 0;
		if (amount > 0 && amount <= 6000) {
			finalPrice = amount;
		} else if (amount > 6000 && amount <= 12000) {
			finalPrice = amount - (amount * 5 / 100);
		} else if (amount > 12000 && amount <= 18000) {
			finalPrice = amount - (amount * 10 / 100);

		} else {
			finalPrice = amount - (amount * 50 / 100);
		}
		return finalPrice;

	}
}
