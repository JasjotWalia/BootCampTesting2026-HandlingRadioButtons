package RadioButtons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.Helper;

public class RadioButtonsDemo {
	public WebDriver driver;
	
	@Test
	public void TestDemoRadioButton() throws InterruptedException {
		driver=Helper.startBrowser("chrome");
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.xpath("//label[@for='male']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[@for='female']")).click();
		driver.quit();
	}
}
