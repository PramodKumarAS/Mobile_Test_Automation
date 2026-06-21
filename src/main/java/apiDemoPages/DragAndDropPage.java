package apiDemoPages;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import io.appium.java_client.android.AndroidDriver;
import myDemoPages.BasePage;

public class DragAndDropPage extends BasePage{
	AndroidDriver _driver;
	
	public DragAndDropPage(AndroidDriver driver) {
		super(driver);
		this._driver=driver;
	}
	
	public void dragAndDrop(String itemName,int x,int y) {
		
		WebElement productElement = _driver.findElement(By.id("io.appium.android.apis:id/"+itemName+""));

		_driver.executeScript("mobile: dragGesture", Map.of(
					"elementId", ((RemoteWebElement)productElement).getId(),
					"endX" ,x,
					"endY" ,y,
					"speed",700				
				));
	}
	
	public String getDragAndDropResult() {
		return _driver.findElement(By.id("io.appium.android.apis:id/drag_result_text")).getText();
	}
}
