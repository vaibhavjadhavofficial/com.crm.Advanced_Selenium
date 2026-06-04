package dwsTestScript;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCase2 extends Base{

	@Test(groups = "regression" ,priority = 0)
	public void socialMedia() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,5000)");

		List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));

		for(WebElement ele : links)
		{
			ele.click();
		}

		ArrayList<String> all = new ArrayList<String>(driver.getWindowHandles());

		driver.switchTo().window(all.get(1));

		driver.findElement(By.xpath("//span[text()='Create new account']")).click();

		Thread.sleep(3000);

		driver.findElement(By.name("firstname")).sendKeys("Vaibhav");

		String value = driver.findElement(By.name("firstname")).getAttribute("value");

		Assert.assertEquals(value, "Vaibhav");
	}
}