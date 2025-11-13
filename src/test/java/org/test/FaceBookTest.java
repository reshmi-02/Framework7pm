package org.test;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.utility.BaseClass;

public class FaceBookTest  extends BaseClass{

	public static void main(String[] args) throws IOException {
		
		
		FaceBookTest.browserLaunch("chrome");
		FaceBookTest.gerurl("https://www.facebook.com/");
		String username = readExcelData("C:\\Users\\Admin\\eclipse-workspace\\Framework_7pm\\ExcelSheet\\testData.xlsx", "data", 1, 0);
		String password = readExcelData("C:\\Users\\Admin\\eclipse-workspace\\Framework_7pm\\ExcelSheet\\testData.xlsx", "data", 1, 1);
	
		System.out.println(username);
		System.out.println(password);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(username);
		
	}
}
