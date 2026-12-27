package com.validorder;

public class OderQualtity {

	public void doSomething(int product, String name) {
		if(product <= 10)
		{
			System.out.println("Product is availabel in the stock:" +product);
		} else {
			System.err.println("Product is not available in the stock:" +product);
		}
	}
}
