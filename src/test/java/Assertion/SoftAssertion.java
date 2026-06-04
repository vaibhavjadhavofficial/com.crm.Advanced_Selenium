package Assertion;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	public static WebDriver driver = null;
	public static SoftAssert soft = null;
	
	@BeforeMethod
	public void PreCondition(){
		soft= new SoftAssert();
		soft.assertNotNull(driver, "driver contains null data");
		WebDriver driver = new ChromeDriver();
		soft.assertNull(driver, "does't contains null ");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		System.out.println("Before method");
		
	}
	@Test
	public void main() {
		
		String expected_Url = "https://demowebshop.tricentis.com/";
		
		
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("vaibhavjadhav@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("vaibhav123");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		String actual_url = driver.getCurrentUrl();
		assertNotEquals(actual_url, expected_Url, "defect is found login successfull with valid credentials");
		WebElement forgot_password = driver.findElement(By.xpath("//span[@class=\"forgot-password\"]"));
		assertTrue(forgot_password.isDisplayed(),"Forgot password element is not displayed");
		WebElement email = driver.findElement(By.id("Email"));
		String text_value = email.getAttribute("value");
		assertFalse(("".equals(text_value)));
		
	
	}
	
	@AfterMethod
	public void postCondition() {
		driver.close();
		System.out.println("after_method");
	}
	
}
