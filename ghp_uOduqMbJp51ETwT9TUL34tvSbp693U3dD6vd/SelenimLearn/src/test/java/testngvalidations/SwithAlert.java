package testngvalidations;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SwithAlert {
	WebDriver driver;

	@Test
	public void openApplication() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");

		driver.manage().window().maximize();

		String expectedTitle = "Register";

		String actualTitle = "Register";

		Assert.assertEquals(actualTitle, expectedTitle);

		System.out.println("Title of the pageis: " + driver.getTitle());

	}

	@Test(priority = 1)
	public void Alertselection() throws InterruptedException {
		Thread.sleep(300);

		WebElement swithto = driver.findElement(By.xpath("(//*[@class='fa fa-angle-down'])[1]"));
		swithto.click();

		WebElement alert = driver.findElement(By.xpath("(//*[contains(text(),'Alerts')])[1]"));
		alert.click();

	}

	@Test(priority = 2)
	public void selectalerttab() throws Exception {

		driver.findElement(By.xpath("//*[contains(text(),\"Alert with OK & Cancel \")]")).click();

		Thread.sleep(100);

		WebElement altclick = driver.findElement(By.xpath("//*[contains(@class,'btn btn-primary')]"));
		altclick.click();
	}

	@Test(priority = 3)
	public void swithtoAlert() throws Exception {
		Thread.sleep(2000);
		String mainpage = driver.getWindowHandle();
		Alert alt = driver.switchTo().alert();

		alt.dismiss();

	}

	@Test(priority = 4, alwaysRun = true)
	public void closebrowser() {
		driver.quit();

	}
}
