package UiTesting;

import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	public class IframeDemo {

		public static void main(String[] args) throws Exception {
			
			WebDriver driver=new ChromeDriver();
			
			driver.get("http://demo.automationtesting.in/Frames.html");
			driver.manage().window().maximize();
			
			WebElement Frame1 = driver.findElement(By.xpath("//Iframe[@name=\"SingleFrame\"]"));
			driver.switchTo().frame(Frame1);
			
			driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("Testing");
			
			driver.switchTo().defaultContent();
			
			driver.findElement(By.xpath("(//*[contains(@class,'analystic')])[2]")).click();
			
			driver.switchTo().frame(1);
			
			driver.switchTo().frame(0);
		
			
			driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Perform");
			
			Thread.sleep(4000);
			
			driver.switchTo().defaultContent();
			driver.findElement(By.xpath("//iframe[contains(@name,\"SingleFrame\")]"));
			System.out.println("completed");
			
			driver.quit();
			
			
			
		}
		
}
