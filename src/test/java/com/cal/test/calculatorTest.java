package com.cal.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.cal.calculator;

public class calculatorTest {
	
	private calculator cal = new calculator();
	

	@Test(description = "verfying the calculate add function", groups = { "sanity", "regression" })
	public void add_twoIntergerNumber_returnSum() {

		Assert.assertEquals(cal.Add(50, 50), 100);
	}

	@Test(description = "verfying the calculate subtract function", groups = { "sanity", "regression" })
	public void subtract_twoIntergerNumber_returnSum() {

		Assert.assertEquals(cal.subtract(50, 50), 0);
	}

	@Test(description = "verfying the calculate multiply function", groups = { "sanity", "regression" })
	public void multiply_twoIntergerNumber_returnResult() {

		Assert.assertEquals(cal.multiply(10, 3), 30);
	}

	@Test(description = "verfying the calculate divide function", groups = { "sanity", "regression" })
	public void divide_twoIntergerNumber_returnResult() {

		Assert.assertEquals(cal.divide(10, 2), 5);
	}
	
	@Test(description = "verfying the calculate divide number by zero", groups = { "sanity", "regression" },expectedExceptions = ArithmeticException.class)
	public void divide_NumberByZero_throwArithmeticException() {
   
		Assert.assertEquals(cal.divide(10, 0), 5);
	}
	
}
