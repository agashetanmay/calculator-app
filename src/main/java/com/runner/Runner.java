package com.runner;

import com.cal.calculator;

public class Runner {

	public static void main(String[] args) {
		calculator cal= new calculator();
		
	System.out.println(cal.Add(5, 10));
	System.out.println(cal.multiply(20, 40));
	
	try {
		System.out.println(cal.divide(40, 0));
	}
	catch(Exception e) {
		System.err.println(e.getMessage());
	}
	
	System.out.println(cal.subtract(20,10));
	
	}

}
 