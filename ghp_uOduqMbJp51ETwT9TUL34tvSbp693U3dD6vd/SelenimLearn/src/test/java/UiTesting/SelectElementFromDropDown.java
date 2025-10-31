package UiTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectElementFromDropDown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("https://demo.automationtesting.in/Register.html");
		
		WebElement year =driver.findElement(By.cssSelector("[placeholder='Year']"));
		
		Select yr = new Select(year);
		
		yr.selectByValue("1993");
		
		WebElement day = driver.findElement(By.id("daybox"));
		
		Select dy = new Select(day);
		dy.selectByIndex(16);
		System.out.println("Selected Day: " + dy.getFirstSelectedOption().getText());
		
		driver.quit();
		

	}

}
