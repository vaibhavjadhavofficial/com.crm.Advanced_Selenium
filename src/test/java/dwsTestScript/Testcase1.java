package dwsTestScript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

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
		driver.findElement(By.id("giftcard_2_Message")).sendKeys("Happy Birthday");

		driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");

		driver.findElement(By.id("add-to-cart-button-2")).click();

		String actual = driver.findElement(By.xpath("//p[@class='content']")).getText();

		Assert.assertEquals(actual, "The product has been added to your shopping cart");
	}
}