package UiTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0, 100);");
		
		WebElement targetElement = driver.findElement(By.xpath("(//*[contains(@class,\"button-2 product-box-add-to-cart-button\")])[2]"));
        js.executeScript("arguments[0].scrollIntoView(true);", targetElement);
		targetElement.click();
		
		WebElement cart = driver.findElement(By.xpath("(//*[contains(text(),\"Shopping cart\")])[1]"));
		
		Thread.sleep(4000);
		
		Actions act = new Actions(driver);
		
		act.moveToElement(cart).perform();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[contains(@class,\"button-1 cart-button\")]")).click();
		
		driver.quit();
		
		
		
		

	}

}
