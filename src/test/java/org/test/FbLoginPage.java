package org.test;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.pom.LoginPom;
import org.utility.BaseClass;

public class FbLoginPage extends BaseClass{

	public static void main(String[] args) throws IOException {
		
		FbLoginPage.browserLaunch("chrome");
		FbLoginPage.gerurl("https://www.facebook.com/");
		
		LoginPom lp=new LoginPom();
		WebElement username = lp.getUsername();
		
		String userdata = FbLoginPage.readExcelData("C:\\Users\\Admin\\eclipse-workspace\\Framework_7pm\\ExcelSheet\\testData.xlsx", "login", 0, 0);
		
		FbLoginPage.elementKeys(username, userdata );
		
		
		
//		FbLoginPage.elementKeys(lp.getUsername(),FbLoginPage.readExcelData("C:\\Users\\Admin\\eclipse-workspace\\Framework_7pm\\ExcelSheet\\testData.xlsx", "login", 0, 0) );
	}
}
