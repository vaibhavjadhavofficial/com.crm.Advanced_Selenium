package dataDrivenTestingFarmeword;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MultipleExcelData {
@Test
public void main() throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream("C:\\Users\\vaibh\\OneDrive\\Desktop\\Selenium.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Login");
	String [][] str = new String[10][2];
	for (int i = 0; i <10; i++) {
		for (int j = 0; j <2; j++) {
			str[i][j]= sh.getRow(i).getCell(j).toString();
			
			
		}
		
	}
	System.out.println(str[1][0]);
	System.out.println(str[1][1]);
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys(str[1][0]);
	driver.findElement(By.id("Password")).sendKeys(str[1][1]);
}
}
