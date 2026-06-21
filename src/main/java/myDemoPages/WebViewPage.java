package myDemoPages;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class WebViewPage  extends BasePage{

	AndroidDriver _driver;
	
	public WebViewPage(AndroidDriver driver) {
		super(driver);
		this._driver = driver;
	}
	
	public void openWebSite(String url) {
		_driver.findElement(By.xpath("//android.widget.EditText[@content-desc=\"URL input field\"]")).sendKeys(url);
		_driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Go To Site button\")")).click();
	}

}
