package dwsTestScript;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Testcase6 extends Base{

	@Test(groups = "regression",priority = 0)
	public void youtube() throws InterruptedException, IOException
	{
		List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));

		for(WebElement ele : links)
		{
			ele.click();
		}

		ArrayList<String> all = new ArrayList<String>(driver.getWindowHandles());

		for(String win : all)
		{
			driver.switchTo().window(win);

			if(driver.getTitle().contains("YouTube"))
			{
				break;
			}
		}

		LocalDateTime dt = LocalDateTime.now();
		String file = dt.toString().replace(":","-");

		TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("./ScreenShot/youtube"+file+".png");

		FileHandler.copy(from, to);

		WebElement search = driver.findElement(By.name("search_query"));

		Assert.assertTrue(search.isDisplayed());

		search.sendKeys("CarryMinati");

		driver.findElement(By.id("search-icon-legacy")).click();

		Thread.sleep(3000);

		for(int i=1;i<all.size();i++)
		{
			driver.switchTo().window(all.get(i));
			driver.close();
		}
	}
}