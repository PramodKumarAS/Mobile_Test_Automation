package myDemoPages;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.appium.java_client.android.AndroidDriver;

public class CheckoutPage extends BasePage {

	AndroidDriver _driver;
	
	public CheckoutPage(AndroidDriver driver) {
		super(driver);
		this._driver = driver;
	}
	
	private By txt_FullName = By.xpath("//android.widget.EditText[@content-desc='Full Name* input field']");
	private By txt_AdressLine1 = By.xpath("//android.widget.EditText[@content-desc='Address Line 1* input field']");
	private By txt_AdressLine2 = By.xpath("//android.widget.EditText[@content-desc='Address Line 2 input field']");
	private By txt_City = By.xpath("//android.widget.EditText[@content-desc='City* input field']");
	private By txt_State = By.xpath("//android.widget.EditText[@content-desc='State/Region input field']");
	private By txt_Zipcode = By.xpath("//android.widget.EditText[@content-desc='Zip Code* input field']");
	private By txt_Country = By.xpath("//android.widget.EditText[@content-desc='Country* input field']");
	private By btn_ToPayment= By.xpath("//android.view.ViewGroup[@content-desc='To Payment button']");
	
	private By txt_CardNumber = By.xpath("//android.widget.EditText[@content-desc='Card Number* input field']");
	private By txt_ExpirationDate = By.xpath("//android.widget.EditText[@content-desc='Expiration Date* input field']");
	private By txt_SecurityCode = By.xpath("//android.widget.EditText[@content-desc='Security Code* input field']");
	private By btn_ReviewOrder= By.xpath("//android.view.ViewGroup[@content-desc='Review Order button']");

	public void fillShippingDetails(String fullName,String address1,String address2,String city,String state,String zipcode,String country) {		
		_driver.findElement(txt_FullName).sendKeys(fullName);
		_driver.findElement(txt_AdressLine1).sendKeys(address1);
		_driver.findElement(txt_AdressLine2).sendKeys(address2);
		_driver.findElement(txt_City).sendKeys(city);
		_driver.findElement(txt_State).sendKeys(state);
		_driver.findElement(txt_Zipcode).sendKeys(zipcode);
		_driver.findElement(txt_Country).sendKeys(country);
		
		_driver.findElement(btn_ToPayment).click();		
	}
	
	public void makePayment(String fullName,String cardNumber,String expData ,String cvv) {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(btn_ReviewOrder));		
		
		_driver.findElement(txt_FullName).sendKeys(fullName);
		_driver.findElement(txt_CardNumber).sendKeys(cardNumber);
		_driver.findElement(txt_ExpirationDate).sendKeys(expData);
		_driver.findElement(txt_SecurityCode).sendKeys(cvv);
		_driver.findElement(btn_ReviewOrder).click();
	}
	
	public HashMap<String,String> getShippingAddress(){
		
		WebElement ele =
				wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//android.view.ViewGroup[@content-desc=\"checkout delivery address\"]")));		

		HashMap<String,String> map = new HashMap<>();
		
		map.put("fullname", ele.findElement(By.xpath("(//android.widget.TextView)[2]")).getText());
		map.put("address", ele.findElement(By.xpath("(//android.widget.TextView)[3]")).getText());
		map.put("cityState", ele.findElement(By.xpath("(//android.widget.TextView)[4]")).getText());
		map.put("country", ele.findElement(By.xpath("(//android.widget.TextView)[5]")).getText());
		
		return map;
	}
	
	public HashMap<String,String> getPaymentMethodDetails(){
		
		WebElement ele =
				wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//android.view.ViewGroup[@content-desc='checkout payment info']")));		

		getShippingfees();
		
		HashMap<String,String> map = new HashMap<>();
		
		map.put("fullName", ele.findElement(By.xpath("(//android.widget.TextView)[2]")).getText());
		map.put("cardNumber", ele.findElement(By.xpath("(//android.widget.TextView)[3]")).getText());
		map.put("expDate", ele.findElement(By.xpath("(//android.widget.TextView)[4]")).getText());
		
		return map;
	}
	
	public String getShippingfees() {
		By ele= By.xpath
				("//android.view.ViewGroup[@content-desc=\"checkout delivery details\"]//android.widget.TextView[contains(@text,'$')]");
		return scrollToElement(ele).getText();
	}
	
	public String getTotalBilledAmount() {
		return _driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"total price\"]")).getText();
	}
	
	public void placeOrder() {
		_driver.findElement(By.xpath("//android.view.ViewGroup[@content-desc=\"Place Order button\"]")).click();
	}
	
	public boolean isCheckoutCompleted() {
		
		WebElement ele =
				wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//android.widget.TextView[@text=\"Checkout Complete\"]")));		

		return ele.isDisplayed();
	}	
}
