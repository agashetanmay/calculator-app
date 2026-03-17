package com.cal.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.cal.calculator;


public class calculator2Test {
	
	private calculator cal = new calculator();
	String data;
	@Test(description = "verfying the calculate divide function", groups = { "sanity", "regression" },enabled=true)
	public void divide_twoIntergerNumber_returnResult() {
//		String browser = "";
		data = System.getProperty("env");
		
		System.out.println("running test:"+data);

		Assert.assertEquals(cal.divide(10, 2), 5);
	}
	
	@Test(description = "verfying the calculate divide number by zero", groups = { "sanity", "regression" },expectedExceptions = ArithmeticException.class,enabled=true)
	public void divide_NumberByZero_throwArithmeticException() {
   
		Assert.assertEquals(cal.divide(10, 0), 0);
	}

}
