package dataDrivenTestingFarmeword;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ReadProperties {
	@Test
	public void Properties() throws IOException {
		java.util.Properties prop = new Properties();
		FileInputStream file = new FileInputStream("C:\\Users\\vaibh\\OneDrive\\Desktop\\Automation_Selenium\\com.crm.Advancedm8\\src\\test\\resources\\Configuration.properties");
		prop.load(file);
		String browser = prop.getProperty("browser");
		System.out.println(browser);
		String url = prop.getProperty("url");
		System.out.println(url);
		String username = prop.getProperty("username");
		System.out.println(username);
		String password = prop.getProperty("password");
		System.out.println(password);
	}

}
