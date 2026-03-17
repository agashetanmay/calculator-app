package com.cal.integration.test;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.cal.calculator;

public class calculatorIT {
     @Test
	public void calculatorIntegrationTest() {
		
		File outputFile = new File("integrationResult.txt");
//		File outputFile2 = new File("integration.txt");
		
		calculator cal = new calculator();
		
	    double addResult = cal.Add(20, 15);
	    double subtractResult = cal.subtract(20, 10);
	    double multiplyResult = cal.multiply(20, 30);
	    double dividResult = cal.divide(75, 15);
	   
	    List<String> actualsLines = Arrays.asList(addResult+"",subtractResult+"",multiplyResult+"",dividResult+"");
	   
		try {
			FileUtils.writeLines(outputFile,actualsLines, true);
			Assert.assertTrue(outputFile .exists(), "intigration Result should be present!!");
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	
		
	}
}



