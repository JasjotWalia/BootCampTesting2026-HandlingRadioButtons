//selenium program using web driver count no. of radio buttons in ease my trip also print text of radio buttons

package RadioButtons;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import utility.Helper;

public class RadioButtons_EaseMyTrip {
	public WebDriver driver;
	
	@Test
	public void TestDemoRadioButton() throws InterruptedException {
		driver=Helper.startBrowser("chrome");
		driver.navigate().to("https://www.easemytrip.com/");

		List<WebElement> rb = driver.findElements(By.xpath("//input[@type='radio']"));
		System.out.println("Total radio buttons: " + rb.size());

	}
}
