package UiTesting;

import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandleDemo {
	public static void main(String[] args) throws Exception {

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
}
