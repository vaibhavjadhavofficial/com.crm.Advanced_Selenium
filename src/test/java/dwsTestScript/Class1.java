package dwsTestScript;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Class1 {
	public class Testcase1 extends Base{

		@Test(groups = "smoke", priority = 0)
		public void giftCard() throws InterruptedException
		{
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,1000)");

			driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

			driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Vishal");
			driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("vishaljadhav@gmail.com");
			driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Vaibhav");
			driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("vaibhav@gmail.com");
			driver.findElement(By.id("giftcard_2_Message")).sendKeys("Happy_Birthday");

			driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
			driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");

			driver.findElement(By.id("add-to-cart-button-2")).click();

			String actual = driver.findElement(By.xpath("//p[@class='content']")).getText();

			Assert.assertEquals(actual, "The product has been added to your shopping cart");
		}
		
		public class TestCase2 extends Base{

			@Test(groups = "regression" ,priority = 1)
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
	}
}
