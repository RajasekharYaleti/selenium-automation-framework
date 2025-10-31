package testngvalidations;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Testgroup {
	
	@Test(groups= {"smoke"})
	
	public void demoLogin() {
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
		driver.quit();

	}
	
	@Test(groups= {"sanity"})
	
	public void Windohandle() throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("http://demo.automationtesting.in/Windows.html");
		driver.manage().window().maximize();

		System.out.println("The title of main window is: " + driver.getTitle());

		WebElement tabwindow = driver
				.findElement(By.xpath("//a//button[@class='btn btn-info'][contains(text(),'click')]"));
		tabwindow.click();

		// driver.findElement(By.xpath("//a//button[@class='btn
		// btn-info'][contains(text(),'click')]")).click();

		Set<String> window = driver.getWindowHandles();

		Iterator<String> iter = window.iterator();

		String mainwindow = iter.next();
		String chaildwindow = iter.next();

		driver.switchTo().window(chaildwindow);

		System.out.println("chaild widow title is: " + driver.getTitle());

		Thread.sleep(500);

		driver.switchTo().window(mainwindow);
		System.out.println("main window title is: " + driver.getTitle());

		driver.quit();
	}
	
	@Test(groups= {"functional"})
	public void LoginAppHRM() {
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
		driver.quit();

}
	
}
