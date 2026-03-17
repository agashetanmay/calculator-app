package com.demo;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;

public class demo {

	public static void main(String[] args) {
		
		File MyFile = new File("demo.text");
		
		//Writing single line
		
		try {
			FileUtils.writeStringToFile(MyFile, "hello my name is tanmay!\n", StandardCharsets.UTF_8,true);
			FileUtils.writeStringToFile(MyFile, "and i am a software QA\n", StandardCharsets.UTF_8,true);
			FileUtils.writeStringToFile(MyFile, "working at PS\n", StandardCharsets.UTF_8,true);
			FileUtils.writeStringToFile(MyFile, "from last 4 years\n", StandardCharsets.UTF_8,true);
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		//Writing multiple line in one go
		
	List<String> userList =	Arrays.asList("tanmay","ram","hanuman","shyam");
	
	try {
		FileUtils.writeLines(MyFile, userList, true);
	} catch (IOException e) {
		
		e.printStackTrace();
	}
	
	//Reading content from file
	String data;
	try {
	data = 	FileUtils.readFileToString(MyFile, StandardCharsets.UTF_8);
	System.out.println(data);
	} catch (IOException e) {
	
		e.printStackTrace();
	}
	
	//Reading file and store it in a list
	List <String> readLine;
	try {
      readLine = FileUtils.readLines(MyFile, StandardCharsets.UTF_8);
      System.out.println(readLine);
	} catch (IOException e) {
		e.printStackTrace();
	}
	
	//print the extension of the demo.txt
	String extension = FilenameUtils.getExtension("demo.txt");
	
	System.out.println(extension);
	
	//print the absulute path of the file
	String filePath = MyFile.getAbsolutePath();
	
	System.out.println(filePath);
	
	//print the fileName
	String fileName = FilenameUtils.getName(filePath);
	
	System.out.println(fileName);
	
	
	

		
		
}
}
