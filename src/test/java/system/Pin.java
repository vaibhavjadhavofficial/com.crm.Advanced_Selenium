package system;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Pin {
	@Test(priority = 0)
	public void Test_009 () {
		System.out.println("Test_009");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.rolls-roycemotorcars.com/en_GB/home.html");
		driver.close();
		fail();
	}
	@Test(priority = 1)
		public void Test_0010 () {
			System.out.println("Test_0010");
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.mercedes-benz.co.in/");
			driver.close();
			fail();

}
}
