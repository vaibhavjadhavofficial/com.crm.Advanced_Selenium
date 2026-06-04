package system;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Leave {
	@Test(priority = 0, groups = "smoke")
	public void Test_007 () {
		System.out.println("Test_007");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.bmw.in/en/index.html");
		driver.close();
		fail();

	}
	@Test(priority = 1)
	public void Test_008 () {
		System.out.println("Test_008");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.toyotabharat.com/");
		driver.close();
		fail();
	}
}