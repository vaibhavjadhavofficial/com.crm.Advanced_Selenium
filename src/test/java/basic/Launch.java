package basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Launch {
	@Test (priority = 0)
	public void main1() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.royalchallengers.com/");
		System.out.println("Welcome To TestNg");
		Thread.sleep(2000);
		driver.close();
		
		
	
	}
	

	

	}


