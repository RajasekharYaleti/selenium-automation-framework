package testngvalidations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OpenMultipleAppilications {
	WebDriver driver;
	
	@BeforeMethod
	public void LaunchtheBrowser() {
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		
	}
	
	@Test
	public void LoginAppHRM() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement name = driver.findElement(By.name("username"));
		name.sendKeys("Admin");
		WebElement pswd = driver.findElement(By.xpath("//*[@type='password']"));
		pswd.sendKeys("admin123");
		
		WebElement login = driver.findElement(By.xpath("//*[contains(@class,\"oxd-button oxd-button--medium oxd-button--main orangehrm-login-button\")]"));
		login.click();
	}
		
		@Test(priority = 1)
		public void LoginDemoApp() {
			driver.get("https://demowebshop.tricentis.com/login");
			driver.findElement(By.id("Email")).sendKeys("rajaekhar@gmail.com");
			driver.findElement(By.name("Password")).sendKeys("Raja@123");
			WebElement LoginButton = driver.findElement(By.xpath("//*[@class=\"button-1 login-button\"]"));
			boolean view = LoginButton.isEnabled();
			Assert.assertTrue(view);
			LoginButton.click();
		
	}
	
	@AfterMethod(alwaysRun = true)
	public void CloseBrowser() {
		driver.quit();
	}

}
