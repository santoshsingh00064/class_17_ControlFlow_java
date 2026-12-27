package com.validorder;

import com.validorder.Driver;

public class Driver {

	public static void main(String[] args) {

		int product = Integer.parseInt(args[0]);
		String name = (args[1]);
		
		OderQualtity orderQualtity = new OderQualtity();
		orderQualtity.doSomething(product, name);
		
		
	}

}
