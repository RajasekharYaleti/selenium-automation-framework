package testngvalidations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTesting {
	WebDriver driver;

	@Parameters({"browser", "url"})
	
	@Test
	public void launchbrowser (String browser,String url) throws Exception
	{
		System.out.println("Launch the browser in: "+browser);
		
		if(browser.equalsIgnoreCase("chrome"));
		{
			driver = new ChromeDriver();
		}
		
		 if(browser.equalsIgnoreCase("gecko"))
		{
			System.setProperty("webdriver.gicko.driver","C:\\Users\\hackathon\\Documents\\Drivers\\geckodriver.exe");
			
		}
		
		else
		{
			System.out.println("unsupported browser");
		}
		
		driver.get(url);
	
	}

	
	@Test
	public void loginapp() throws Exception {
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement name = driver.findElement(By.name("username"));
		name.sendKeys("Admin");
		WebElement pswd = driver.findElement(By.xpath("//*[@type='password']"));
		pswd.sendKeys("admin123");
		
		Thread.sleep(2000);
		
		WebElement login = driver.findElement(By.xpath("//*[contains(@class,\"oxd-button oxd-button--medium oxd-button--main orangehrm-login-button\")]"));
		login.click();
		
		driver.quit();
	}

}
