package basic;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigurationAnnotation {
	@BeforeClass 
	public void BeforeClass() {
		System.out.println("Before class");
	}
	@BeforeSuite
	public void BeforeSuit() {
		System.out.println("BeforeSuite");
	}
	@BeforeMethod 
	public void BeforeMethod() {
		System.out.println("BeforeMethod");
		
	}
//	@BeforeGroups 
//	public void BeforeGroup() {
//		System.out.println("BeforeGroup");
		
//	}
	@Test
	public void test() {
		System.out.println("Main 1");
	}
	
	@AfterClass
	public void AgfterClass() {
		System.out.println("After Class");
	}
	@AfterMethod
	public void AfterMethod() {
		System.out.println("After Method");
	}
	@AfterSuite
	public void AfterSuite() {
		System.out.println("After Suite");
	}
	@BeforeTest
	public void BeforeTest() {
		System.out.println("After Test");
	}
		
//	}public ConfigurationAnnotation() {
		// TODO Auto-generated constructor stub
//	}@AfterGroups 
//	public void AfterGroup() {
//		System.out.println("After Group");
//	}
	@AfterTest
	public void AfterTest() {
		System.out.println("After Test");
	}
}
