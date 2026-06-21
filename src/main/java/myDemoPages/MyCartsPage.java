package myDemoPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;

public class MyCartsPage extends BasePage {

	private AndroidDriver _driver;

	public MyCartsPage(AndroidDriver driver) {
		super(driver);
		this._driver=driver;
	}
	
	private By msg_cartEmpty = By.xpath("//android.widget.TextView[@text='Oh no! Your cart is empty. Fill it up with swag to complete your purchase']");
	
	public boolean isCartEmpty() {
		return _driver.findElement(msg_cartEmpty).isDisplayed();
	}

	
	public boolean isAddedItemVisible(String productName) {
		return _driver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")).isDisplayed();
	}	
	
	 public String getTheProductPrice(String productName) {
		 WebElement productParentElement = _driver.findElement(
				 (By.xpath("//android.widget.TextView[@content-desc='product label' and @text='"+productName+"']/ancestor::android.view.ViewGroup")));		 
		 
		return productParentElement.findElement(By.xpath("//android.widget.TextView[@content-desc='product price']")).getAttribute("text");
	 }
}