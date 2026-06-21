package myDemoPages;

import org.openqa.selenium.By;

import io.appium.java_client.android.AndroidDriver;

public class LoginPage extends BasePage{

	private AndroidDriver _driver;
	
	public LoginPage(AndroidDriver driver) {
		super(driver);
		this._driver=driver;
	}
	
	private By txt_userName = By.xpath("//android.widget.EditText[@content-desc='Username input field']");
	private By txt_password = By.xpath("//android.widget.EditText[@content-desc='Password input field']");
	private By btn_login = By.xpath("//android.view.ViewGroup[@content-desc='Login button']");
	
	public void loginToApp(String userName,String password) {
		_driver.findElement(txt_userName).sendKeys(userName);
		_driver.findElement(txt_password).sendKeys(password);
		_driver.findElement(btn_login).click();	
	}
}
