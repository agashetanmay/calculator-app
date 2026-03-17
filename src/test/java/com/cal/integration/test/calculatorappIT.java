package com.cal.integration.test;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.cal.calculator;

public class calculatorappIT {
	 File outputFile2;
	 calculator cal;
	 File outputFile;
	 
   @BeforeTest(description="setup the cal object and artifact folder")
	public void setup() {
	    
	    outputFile2 = new File("target/integrationTest");
		if (!outputFile2.exists()) {
			outputFile2.mkdir();
		}
	
		 outputFile = new File(outputFile2, "integrationResult2.txt");
		
   }
	
	@Test(description="verify output file is created and content is matched ",groups= {"integration"})
	public void calculatorIntegrationTest() {
		calculator cal = new calculator();
		double addResult = cal.Add(20, 15);
		double subtractResult = cal.subtract(20, 10);
		double multiplyResult = cal.multiply(20, 30);
		double dividResult = cal.divide(75, 15);

		List<String> lines = Arrays.asList(addResult + "", subtractResult + "", multiplyResult + "", dividResult + "");
		try {
			FileUtils.writeLines(outputFile, lines, true);
			Assert.assertTrue(outputFile.exists(), "intigration Result should be present!!");
		} catch (IOException e) {
			e.printStackTrace();
		}
		try {
			List<String> actualsLines = FileUtils.readLines(outputFile, StandardCharsets.UTF_8);
			Assert.assertEquals(actualsLines, lines, "mismatched found in line");
		} catch (IOException e) {

			e.printStackTrace();
		}

	}

}
