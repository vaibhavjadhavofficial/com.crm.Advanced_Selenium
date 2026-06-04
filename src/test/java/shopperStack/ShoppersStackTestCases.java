package shopperStack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ShoppersStackTestCases {
	@Test
	public void TC_SignUp_001() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://shoppersstack.com/");
		driver.findElement(By.id("loginBtn")).click();
		
	}
	@Test
	public void TC_SignUp_002() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://shoppersstack.com/");
		driver.findElement(By.id("loginBtn")).click();
		
	}
	@Test
	public void TC_SignUp_003() {
		
	}

}
