package testngvalidations;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assesment1 {

	WebDriver driver;

	@BeforeMethod
	public void setbrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://demowebshop.tricentis.com/");
	}

	@Test
	public void testComputerDesktopSelection() throws Exception {

		WebElement computer = driver.findElement(By.xpath("(//*[contains(text(),'Computers')])[1]"));

		Thread.sleep(100);

		Actions act = new Actions(driver);
		act.moveToElement(computer).perform();

		Thread.sleep(4000);

		driver.findElement(By.xpath("(//*[contains(text(),\"Desktops\")])[1]")).click();

		WebElement selectdropdownn = driver.findElement(By.name("products-orderby"));

		Select positionSelect = new Select(selectdropdownn);
		List<WebElement> positionOptions = positionSelect.getOptions();

		System.out.println("Number of options in 'Position' dropdown: " + positionOptions.size());
		Assert.assertTrue(positionOptions.size() > 0, "No options in 'Position' dropdown");

		WebElement selectdesktop = driver
				.findElement(By.xpath("//*[contains(text(),'Build your own cheap computer')]"));
		selectdesktop.click();

		WebElement Processor = driver.findElement(By.id("product_attribute_72_5_18_52"));
		Processor.click();

		WebElement RAM = driver.findElement(By.id("product_attribute_72_6_19_91"));
		RAM.click();

		WebElement HDD = driver.findElement(By.id("product_attribute_72_3_20_57"));
		HDD.click();

		WebElement Software = driver.findElement(By.id("product_attribute_72_8_30_93"));
		Software.click();

		WebElement qtychange = driver.findElement(By.id("addtocart_72_EnteredQuantity"));
		qtychange.clear();
		qtychange.sendKeys("2");

		driver.findElement(By.id("add-to-cart-button-72")).click();

		Thread.sleep(1000);

	}

	@AfterMethod(alwaysRun = true)

	public void closeBrowser() {
		driver.quit();
	}

}
