package apiDemoPages;

import org.openqa.selenium.By;

import io.appium.java_client.android.AndroidDriver;
import myDemoPages.BasePage;

public class ViewsPage extends BasePage {
	AndroidDriver _driver;
	
	public ViewsPage(AndroidDriver driver) {
		super(driver);
		this._driver=driver;
	}
	
	public void openViewsItem(String viewMenuName) {
		_driver.findElement(By.xpath("//android.widget.TextView[@content-desc='"+viewMenuName+"']")).click();
	}
}
