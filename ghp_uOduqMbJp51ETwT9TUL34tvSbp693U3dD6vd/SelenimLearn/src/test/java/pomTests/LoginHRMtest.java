package pomTests;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import pages.LoginHRMPage;

public class LoginHRMtest {
	WebDriver driver;
	
	@Test
	public void checkLoginHRM() throws Exception {
		
		driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/login");
		
		driver.manage().window().maximize();
		
		LoginHRMPage loginPage = PageFactory.initElements(driver, LoginHRMPage.class);
		
		/* driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); */
		
		loginPage.clickrigesterbutton();
		loginPage.clickongender();
		Actions act = new Actions(driver);
		act.sendKeys(Keys.RETURN);
		loginPage.enterusername("Rajasekhar");
		act.sendKeys(Keys.RETURN);
		loginPage.enterlastname("Yaleti");
		act.sendKeys(Keys.RETURN);
		loginPage.entermailId("rajaekhar@gmail.com");
		act.sendKeys(Keys.RETURN);
		loginPage.enterpaswrd("Sekhar@123");
		act.sendKeys(Keys.RETURN);
		loginPage.enterconfirmpass("Sekhar@123");
		act.sendKeys(Keys.RETURN);
		loginPage.verifySubmitBtn();
		loginPage.clickonsubmit();
		loginPage.VerifyErrorMessage();
		
		Thread.sleep(3000);
		
		
		
	}
	
	@Test(priority = 1)
	public void closebrowser() {
		driver.quit();
	}
	
	

}
