package myDemoPages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.appium.java_client.android.AndroidDriver;

public class HomePage extends BasePage{

	AndroidDriver _driver;
	
	public HomePage(AndroidDriver driver) {
		super(driver);
		this._driver = driver;
	}
	
	 private By btn_leftMenu = By.xpath("//android.view.ViewGroup[@content-desc='open menu']/android.widget.ImageView");
	 private By btn_myCarts = By.xpath("//android.view.ViewGroup[@content-desc='cart badge']/android.widget.ImageView");
	 private By btn_login = By.xpath("//android.view.ViewGroup[@content-desc='menu item log in']");
	 private By ele_productScreen = By.xpath("//android.view.ViewGroup[@content-desc='products screen']");
	 private By btn_webView = By.xpath("//android.view.ViewGroup[@content-desc='menu item webview']");
	 
	 public boolean isProductScreenVisible() {
		 
		 WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(ele_productScreen));
		 return ele.isDisplayed();
	 }
	 
	 public void openLoginPage() {
		 _driver.findElement(btn_leftMenu).click();
		 
		 wait.until(ExpectedConditions.visibilityOfElementLocated(btn_login)).click();
	 }
	 
	 public void openProductItem(String productName) {
		 By productElement = By.xpath("//android.widget.TextView[@content-desc='store item text' and @text='"+productName+"']");
		 scrollToElement(productElement).click();
	 }
	 
	 public void openMyCarts() {
		 _driver.findElement(btn_myCarts).click();
	 }
	 
	 public String getTheProductPrice(String productName) {
		 By productParentBy = 
				 (By.xpath("//android.widget.TextView[@content-desc='store item text' and @text='"+productName+"']/ancestor::android.view.ViewGroup[@content-desc=\"store item\"]"));
		 scrollToElement(productParentBy);
		 
		 WebElement productParentElement = _driver.findElement(productParentBy);
		 
		return productParentElement.findElement(By.xpath("//android.widget.TextView[@content-desc='store item price']")).getAttribute("text");
	 }
	 
	 public void openWebView() {
		 _driver.findElement(btn_leftMenu).click();

		 _driver.findElement(btn_webView).click();
	 }
	 
}