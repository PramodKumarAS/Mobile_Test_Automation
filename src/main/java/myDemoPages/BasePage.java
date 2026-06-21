package myDemoPages;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;

public class BasePage {
	
	public AndroidDriver _driver;
	public WebDriverWait wait;
	
	public BasePage(AndroidDriver driver) {
		this._driver=driver;
		wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	public WebElement scrollToElement(By element) {
		
		while(_driver.findElements(element).isEmpty()) {
			_driver.executeScript("mobile: scrollGesture", Map.of(
	                "left", 100,
	                "top", 100,
	                "width", 800,
	                "height", 1200,
	                "direction", "down",
	                "percent", 3.0
			));
		}			
		
		return _driver.findElement(element);
	}
}
