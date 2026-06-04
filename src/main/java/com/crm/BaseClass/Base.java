package com.crm.BaseClass;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class Base {

	
		public static ChromeDriver driver = null;
		@BeforeClass
		public  void precondtion() {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demowebshop.tricentis.com/");
			System.out.println("precondition");
			
		}
		@BeforeMethod
		public  void login() {
			driver.findElement(By.className("ico-login")).click();
			driver.findElement(By.id("Email")).sendKeys("vaibhavjadhav@gmail.com");
			driver.findElement(By.id("Email")).sendKeys("vaibhav123");
			driver.findElement(By.cssSelector("//input[@class=\"button-1.login-button\"]")).click();
			
		}
		@AfterMethod
		public  void logout() {
			driver.findElement(By.className("ico-logout")).click();
			
		}
		@AfterClass
		public void PostCondition() {
			System.out.println("postCondition");
			driver.close();
			
		}

	}



