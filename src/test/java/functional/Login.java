package functional;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Login {
	
	@Test(priority = 0)
	public void Test_005 () {
		System.out.println("Test_005");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.yamaha-motor-india.com/");
		driver.close();

	}
	@Test(priority = 1)
	public void Test_006 () {
		System.out.println("Test_006");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.jaguar.com/en-in/jdx/index.html");
		driver.close();
	
	}
}