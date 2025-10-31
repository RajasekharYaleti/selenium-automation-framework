package UiTesting;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowHandels {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://demo.automationtesting.in/Windows.html");
		driver.manage().window().maximize();

		System.out.println("The title of main window is: " + driver.getTitle());

		WebElement tabwindow = driver.findElement(By.xpath("(//*[contains(@class,\"analystic\")])[2]"));
		tabwindow.click();

		WebElement chid = driver.findElement(By.xpath("//*[contains(@class,\"btn btn-primary\")]"));
		chid.click();

		driver.switchTo().newWindow(WindowType.TAB); // Use WindowType.WINDOW for a new window
		driver.get("https://www.selenium.dev");
		System.out.println("New Tab Title: " + driver.getTitle());

		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("http://demo.automationtesting.in/Windows.html");
		System.out.println("New Window Title: " + driver.getTitle());

		Set<String> allWindowHandles = driver.getWindowHandles();
		for (String windowHandle : allWindowHandles) {
			driver.switchTo().window(windowHandle);
			System.out.println("Current Window Title: " + driver.getTitle());

			// driver.quit();

		}

	}

}
