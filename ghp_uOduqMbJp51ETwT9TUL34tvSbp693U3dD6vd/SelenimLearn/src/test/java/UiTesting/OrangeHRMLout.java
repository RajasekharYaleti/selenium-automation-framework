package UiTesting;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRMLout {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement name = driver.findElement(By.name("username"));
		name.sendKeys("Admin");
		WebElement pswd = driver.findElement(By.xpath("//*[@type='password']"));
		pswd.sendKeys("admin123");
		
		WebElement login = driver.findElement(By.xpath("//*[contains(@class,\"oxd-button oxd-button--medium oxd-button--main orangehrm-login-button\")]"));
		login.click();
		
       WebElement validUser = driver.findElement(By.xpath("//*[contains(@class,\"oxd-topbar-header-userarea\")]/ul/li/span/img "));
       validUser.click();
       
       WebElement logOut = driver.findElement(By.xpath("(//*[contains(@class,\"oxd-userdropdown-link\")])[4]"));
       logOut.click();
       
      String title = driver.getTitle();
       
       System.out.println("Title of the page is: "+ title);
       
       driver.quit();
	}

}
