package basic;

import org.testng.annotations.AfterClass;

import com.crm.BaseClass.Base;

public class ConfugurationDWS extends Base {
@AfterClass
public void main1 () {
	precondtion();
	PostCondition();
	driver.get("https://demowebshop.tricentis.com/");

	}
}