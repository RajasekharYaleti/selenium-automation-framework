package testngvalidations;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class DataProviderDemo {
	WebDriver driver;
  @Test(dataProvider = "dp")
  public void f(String Username, String Password) {
	  
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement name = driver.findElement(By.name("username"));
		name.sendKeys(Username);
		WebElement pswd = driver.findElement(By.xpath("//*[@type='password']"));
		pswd.sendKeys(Password);
		
		WebElement login = driver.findElement(By.xpath("//*[contains(@class,\"oxd-button oxd-button--medium oxd-button--main orangehrm-login-button\")]"));
		login.click();
		
     WebElement validUser = driver.findElement(By.xpath("//*[contains(@class,\"oxd-topbar-header-userarea\")]/ul/li/span/img "));
     validUser.click();
     
     WebElement logOut = driver.findElement(By.xpath("(//*[contains(@class,\"oxd-userdropdown-link\")])[4]"));
     logOut.click();
     
  }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { "Admin", "admin123" },
      new Object[] { "Rajasekhar", "raja@123" },
    };
  }
  @BeforeClass
  public void beforeClass() {
	  driver = new ChromeDriver();
  }

  @AfterClass(alwaysRun = true)
  public void afterClass() {
	  driver.quit();
	  
  }

}
