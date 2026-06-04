//package Assertion;
//
//import static org.testng.Assert.assertFalse;
//import static org.testng.Assert.assertNotEquals;
//import static org.testng.Assert.assertTrue;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//
//public class AssertionMethod_AssertNotEquals {
//	WebDriver driver = null;
//	
//	@BeforeMethod
//	public void PreCondition(){
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://demowebshop.tricentis.com/");
//		
//	}
//	@Test
//	public void main() {
//		
//		String expected_Url = "https://demowebshop.tricentis.com/";
//		
//		
//		driver.findElement(By.className("ico-login")).click();
//		driver.findElement(By.id("Email")).sendKeys("vaibhavjadhav@gmail.com");
//		driver.findElement(By.id("Password")).sendKeys("vaibhav123");
//		driver.findElement(By.cssSelector(".button-1.login-button")).click();
//		String actual_url = driver.getCurrentUrl();
//		assertNotEquals(actual_url, expected_Url, "defect is found login successfull with valid credentials");
//		WebElement forgot_password = driver.findElement(By.xpath("//span[@class=\"forgot-password\"]"));
//		assertTrue(forgot_password.isDisplayed(),"Forgot password element is not displayed");
//		WebElement email = driver.findElement(By.id("Email"));
//		String text_value = email.getAttribute("value");
//		assertFalse(("".equals(text_value)));
//		
//	
//	}
//	
//	@AfterMethod
//	public void postCondition() {
//		driver.close();
//		System.out.println("after_method");
//	}
//	
//}

package Assertion;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AssertionMethod_AssertNotEquals {

    WebDriver driver;

    @BeforeMethod
    public void PreCondition() {

        driver = new ChromeDriver(); // Fixed: removed WebDriver keyword

        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void main() {

        String expected_Url = "https://demowebshop.tricentis.com/";

        driver.findElement(By.className("ico-login")).click();

        driver.findElement(By.id("Email"))
                .sendKeys("vaibhavjadhav@gmail.com");

        driver.findElement(By.id("Password"))
                .sendKeys("vaibhav123");

        driver.findElement(By.cssSelector(".button-1.login-button"))
                .click();

        String actual_url = driver.getCurrentUrl();

        assertNotEquals(
                actual_url,
                expected_Url,
                "Defect found: Login was not successful");

        // Verify user account link is displayed after login
        WebElement account =
                driver.findElement(By.className("account"));

        assertTrue(
                account.isDisplayed(),
                "Account link is not displayed after login");

        // Verify account email is displayed
        String accountText = account.getText();

        assertFalse(
                accountText.isEmpty(),
                "Account email is empty");
    }

    @AfterMethod
    public void postCondition() {

        if (driver != null) {
            driver.quit();
        }

        System.out.println("after_method");
    }
}
