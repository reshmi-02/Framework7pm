package org.test;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleJunit {
	public static WebDriver driver;
	
	@BeforeClass
	public static void beforeclass() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
//	System.out.println("Before class");
	}
	
	@AfterClass
	public static void afterclass() {
		System.out.println("Test case Completed");
	}
	
	@Before
	public void before() {
		
		driver.navigate().refresh();
	}
	
	@After
	public void after() {
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.navigate().back();
//		System.out.println("After");
	}
	
	//@Ignore
	@Test
	public void tc02() {
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("oranium");
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("123");
		driver.findElement(By.xpath("//button[@name='login']")).click();
		System.out.println("test case 02");
//		System.out.println(10/0);
	}
	
	@Test
	public void tc01() {
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("oranium");
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("123");
		driver.findElement(By.xpath("//button[@name='login']")).click();
	System.out.println("test case 01");
	}
	

}
