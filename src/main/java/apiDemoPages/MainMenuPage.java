package apiDemoPages;

import org.openqa.selenium.By;

import io.appium.java_client.android.AndroidDriver;
import myDemoPages.BasePage;

public class MainMenuPage extends BasePage{

	AndroidDriver _driver;
	
	public MainMenuPage(AndroidDriver driver) {
		super(driver);
		this._driver=driver;
	}
	
	public void openMenuItem(String menuName) {
		_driver.findElement(By.xpath("//android.widget.TextView[@content-desc='"+menuName+"']")).click();
	}
}
