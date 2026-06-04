package dwsTestScript;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Testcase5 extends Base {

	@Test(groups = "smoke",priority = 0)
	public void twitter() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,5000)");

		List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));

		for(WebElement ele : links)
		{
			ele.click();
		}

		ArrayList<String> all = new ArrayList<String>(driver.getWindowHandles());

		driver.switchTo().window(all.get(5));

		WebElement create = driver.findElement(By.linkText("Create account"));

		Assert.assertTrue(create.isEnabled());

		create.click();

		Thread.sleep(3000);

		driver.findElement(By.name("name")).sendKeys("Vaibhav");
		driver.findElement(By.name("phone_number")).sendKeys("9876543210");
		driver.findElement(By.name("password")).sendKeys("vaibhav123");

		driver.close();
	}
}