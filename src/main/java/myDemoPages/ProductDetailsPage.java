package myDemoPages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.appium.java_client.android.AndroidDriver;

public class ProductDetailsPage extends BasePage {

	private AndroidDriver _driver;

	public ProductDetailsPage(AndroidDriver driver) {
		super(driver);
		this._driver=driver;
	}

	private By btn_AddToCart = By.xpath("//android.view.ViewGroup[@content-desc='Add To Cart button']");

	public void addToCarts() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(btn_AddToCart)).click();
	}
	
	public void proceedToCheckout() {
		
		_driver.findElement(By.xpath("//android.view.ViewGroup[@content-desc='Proceed To Checkout button']")).click();
		
	}
	
	public String getTheProductPrice(String produtName) {
		return _driver.findElement(By.xpath("//android.widget.TextView[@content-desc='product price']")).getText();
	}
}