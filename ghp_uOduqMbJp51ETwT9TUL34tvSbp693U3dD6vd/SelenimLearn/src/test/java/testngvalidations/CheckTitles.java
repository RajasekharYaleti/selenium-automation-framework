package testngvalidations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class CheckTitles {
	
	@BeforeSuite
	public void setproperty() {
		System.out.println("Set the system property");
	}
	
	@BeforeClass
	public void launchBrowser() {
		System.out.println("open the browser");
		
	}
	
	@BeforeMethod
	public void entertUrl() {
		System.out.println("Open the URL");
		
	}
	
	@Test
	public void checktitle() {
		System.out.println("check the title of the page");
	}
	
	@AfterMethod
	public void loggout() {
		System.out.println(" log out from the application");
	}
	
	@AfterClass
	public void closeBrowser() {
		System.out.println("close the browser");
	}
	
	@AfterSuite
	public void results() {
		System.out.println("Results displayed");
	}
	
	
	

}
