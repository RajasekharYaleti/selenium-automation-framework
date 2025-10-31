package testngvalidations;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethods {
	WebDriver driver;

	@Test
	public void launchBrowser() {
		System.out.println("Open the Application");
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		String expectedTitle = "OrangeHRM";
		
		String actualTitle = driver.getTitle();
	    System.out.println(actualTitle);
	    
	    Assert.assertEquals(actualTitle, expectedTitle);
		
	}
	@Test(priority = 1, dependsOnMethods = "launchBrowser")
	
	public void Login() {
		System.out.println("Login to the Application");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement name = driver.findElement(By.name("username"));
		name.sendKeys("Admin");
		WebElement pswd = driver.findElement(By.xpath("//*[@type='password']"));
		pswd.sendKeys("admin123");
		WebElement login = driver.findElement(By.xpath("//*[contains(@class,\"oxd-button oxd-button--medium oxd-button--main orangehrm-login-button\")]"));
		login.click();
	}
	
	@Test(priority = 2, dependsOnMethods = "Login")
	
	public void logout() {
		System.out.println("Logout from the Application");
		WebElement validUser = driver.findElement(By.xpath("//*[contains(@class,\"oxd-topbar-header-userarea\")]/ul/li/span/img "));
	       validUser.click();
	       
	       WebElement logOut = driver.findElement(By.xpath("(//*[contains(@class,\"oxd-userdropdown-link\")])[4]"));
	      boolean view = logOut.isEnabled();
	       Assert.assertTrue(view);
	       logOut.click();
	}
	       
	       @Test(dependsOnMethods = "logout", alwaysRun = true)
	       public void closebrowser() {
	    	   driver.quit();
	    	   
	       }
	}





