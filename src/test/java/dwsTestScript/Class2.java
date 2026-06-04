package dwsTestScript;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Class2 {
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
		public class Testcase4 extends Base {

			@Test(groups = "regression",priority = 1)
			public void dropdowns() throws InterruptedException
			{
				driver.findElement(By.linkText("Digital downloads")).click();

				WebElement sort = driver.findElement(By.id("products-orderby"));
				WebElement display = driver.findElement(By.id("products-pagesize"));
				WebElement view = driver.findElement(By.id("products-viewmode"));

				Assert.assertTrue(sort.isEnabled());
				Assert.assertTrue(display.isEnabled());
				Assert.assertTrue(view.isEnabled());

				Select s1 = new Select(sort);

				List<WebElement> sortOptions = s1.getOptions();

				for(WebElement ele : sortOptions)
				{
					System.out.println(ele.getText());
				}

				for(int i=0;i<sortOptions.size();i++)
				{
					s1.selectByIndex(i);
				}

				Select s2 = new Select(display);

				List<WebElement> displayOptions = s2.getOptions();

				for(WebElement ele : displayOptions)
				{
					System.out.println(ele.getText());
				}

				for(int i=0;i<displayOptions.size();i++)
				{
					s2.selectByIndex(i);
				}

				Select s3 = new Select(view);

				List<WebElement> viewOptions = s3.getOptions();

				for(WebElement ele : viewOptions)
				{
					System.out.println(ele.getText());
				}

				for(int i=0;i<viewOptions.size();i++)
				{
					s3.selectByIndex(i);
				}

			}
		}
	}
}

