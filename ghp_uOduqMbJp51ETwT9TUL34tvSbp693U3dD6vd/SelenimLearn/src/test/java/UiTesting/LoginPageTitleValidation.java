package UiTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPageTitleValidation {

	public static void main(String[] args) {
		
		// Point 1
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//point 2 & 3
		driver.get("https://demowebshop.tricentis.com/");
		String Title = driver.getTitle();
		int titleLength = Title.length();

		//Point 4
		System.out.println("Get title: "+ Title);
		System.out.println("Get Title lenght: "+ titleLength);
		
		// Point 5
		String pageURL = driver.getCurrentUrl();
		System.out.println("Current URL "+pageURL);
		
		//Point 6
		if(pageURL.equals(pageURL)) {
			System.out.println("The Correct Page URL");
		} else {
			System.out.println("The Incorrect page URL");
		}
		
		//Point 7
		String pageSource = driver.getPageSource();
		int pageSourceLength = pageSource.length();
		
		System.out.println("PageSource Leanght "+ pageSource);
		driver.close();

	}

}
