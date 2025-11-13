package org.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {
	
	public static WebDriver driver;
	static JavascriptExecutor js;
	
//	browser launch
	public  static WebDriver browserLaunch(String browser) { //chrome , edge , firefox
		
		String browserName = browser.toLowerCase();
		
		
		if(browserName.equals("chrome")) {
			driver = new ChromeDriver();
//			driver.get(url);
		}
		else if(browserName.equals("edge")) {
			driver = new EdgeDriver();
//			driver.get(url);
		}
		
		else if(browserName.equals("firefox")) {
			driver=new FirefoxDriver();
//			driver.get(url);
		}
			
		return driver;
	}
	
	
//	url launch
	public static  void gerurl(String url) {
			driver.get(url);
	}
	
	
//	excel read 
	public static  String readExcelData(String path,String sheetName,int rowNum,int cellNum) throws IOException {
		
		File f = new File(path);
		FileInputStream stream = new FileInputStream(f);
		
		Workbook wb = new XSSFWorkbook(stream);
		
		Cell cell = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum);
		
		DataFormatter format = new DataFormatter();
		String cellvalue = format.formatCellValue(cell);
		
		wb.close();
		
		return cellvalue;
	}
	
	
//	send values 
	public  static void elementKeys(WebElement element,String text) {
		
	try {
		element.sendKeys(text);
	}
	catch(Exception e) {
		 js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','"+text+"')",element );
	}
		
	}
	
	
//	element click 
	public static void elementclick(WebElement element) {
		try {
			element.click();
		}
		catch(Exception e) {
			 js = (JavascriptExecutor)driver;
			 js.executeScript("arguments[0].click()",element );
		}
	}
	
	
}
