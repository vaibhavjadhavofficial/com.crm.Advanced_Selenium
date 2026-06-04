package dataDrivenTestingFarmeword;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.Data.Path;
import com.crm.Data.ReadFromExcel1;

public class RealTimeMultiple {
	@Test
	public void main () throws EncryptedDocumentException, IOException {
		String [][] str = ReadFromExcel1.multipleDara(Path.getDwsLogin(), "Login");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().window().im
	}

}
