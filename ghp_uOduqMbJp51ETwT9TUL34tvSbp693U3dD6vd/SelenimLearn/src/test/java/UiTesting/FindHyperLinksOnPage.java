package UiTesting;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindHyperLinksOnPage {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	
		driver.get("https://demowebshop.tricentis.com/");
		
		int Count = 0;
		
		List<WebElement> link = driver.findElements(By.tagName("a"));

		System.out.println("Total Number of links on page is: "+ link.size());
		
		driver.quit();
	}

}
