package dataDrivenTestingFarmeword;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SameButDifferent {
	@DataProvider (name = "dwsLogin")
	public Object [][]  sender() {
		Object [][] obj = new Object[3][2];
		obj[0][0] = "admin1@gmail.com";
		obj[0][1] = "admin01";
		obj[1][0]= "admin2@gamil.com";
		obj[1][1]= "admin02";
		obj[2][0]="admin03@gmail.com";
		obj[2][1]= "admin03";
		return obj;
		
	}
	@Test(dataProvider = "dwsLogin")
	public void receiver(String username, String password) {
		System.out.println(username);
		System.out.println(password);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.close();
		
	}

}

