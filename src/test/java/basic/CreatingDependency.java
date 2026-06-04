package basic;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

public class CreatingDependency {
	@Test(priority = 1, dependsOnMethods = "register")
	
	public void login () {
		
		System.out.println("Login Successfull");
		
		
	}
	
	@Test (priority = 0)
	public void register() {
		fail("TEst Case fail, Registration not done");
		System.out.println("Registration Done");
		
	}
	@Test(priority = 2, dependsOnMethods = {"register" , "login"})
	public void homePage() {
		System.out.println("HomePage open");
	}

}
