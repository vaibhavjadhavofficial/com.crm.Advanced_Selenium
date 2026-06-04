package dwsTestScript;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Testcase3 extends Base {

	@Test(groups = "smoke", priority = 0)
	public void digitalDownload() throws InterruptedException
	{
		driver.findElement(By.linkText("Digital downloads")).click();

		List<WebElement> addCart = driver.findElements(By.xpath("//input[@value='Add to cart']"));

		for(WebElement ele : addCart)
		{
			ele.click();
		}

		driver.findElement(By.linkText("Shopping cart")).click();

		List<WebElement> prices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));

		double max = 0;
		int index = 0;

		for(int i=0;i<prices.size();i++)
		{
			String price = prices.get(i).getText().replace("$","");
			double d = Double.parseDouble(price);

			if(d>max)
			{
				max = d;
				index = i;
			}
		}

		List<WebElement> remove = driver.findElements(By.name("removefromcart"));
		remove.get(index).click();

		driver.findElement(By.name("updatecart")).click();

		Assert.assertTrue(driver.getPageSource().contains("Your Shopping Cart is empty!"));
	}
}