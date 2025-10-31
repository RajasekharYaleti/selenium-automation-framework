package UiTesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TabActions {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement name = driver.findElement(By.name("username"));
		name.sendKeys("Admin");
		

		WebElement pswd = driver.findElement(By.xpath("//*[@type='password']"));
        
		Actions act = new Actions(driver);
		
		act.moveToElement(pswd).perform();
		
		act.contextClick().perform();
		
		pswd.sendKeys("admin123");
		
       
		Thread.sleep(100);
		
		WebElement body = driver.findElement(By.xpath("//*[@class='oxd-text oxd-text--p'][1]"));
		
		act.moveToElement(body).perform();
		
		body.click();
		
		Thread.sleep(100);

		act.sendKeys(Keys.RETURN).perform();

		WebElement login = driver.findElement(By.xpath(
				"//*[contains(@class,\"oxd-button oxd-button--medium oxd-button--main orangehrm-login-button\")]"));
		login.click();

		
		
		
		

	}

}
