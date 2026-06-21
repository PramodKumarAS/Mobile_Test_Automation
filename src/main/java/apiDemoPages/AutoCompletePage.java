package apiDemoPages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import myDemoPages.BasePage;

public class AutoCompletePage extends BasePage {
	AndroidDriver _driver;
	
	public AutoCompletePage(AndroidDriver driver) {
		super(driver);
		this._driver=driver;
	}
	
	public void openAutocompleteType(String type) {
		_driver.findElement(By.xpath("//android.widget.TextView[@content-desc='"+type+"']")).click();
	}
	
	public void setCountryField(String country) {		
		WebElement searchBox = _driver.findElement(By.id("io.appium.android.apis:id/edit"));

		searchBox.click();
		searchBox.sendKeys(country);
	}
	
	public List<String> getCountrySuggestions() {

		By suggestions = AppiumBy.xpath(
			    "//android.widget.ListView[@focused='true']/android.widget.TextView"
			);
	    List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(suggestions));

	    return elements.stream()
	            .map(WebElement::getText)
	            .filter(text -> !text.isBlank())
	            .toList();
	}	
	
	public void selectFromSuggestion(String country) {
		_driver.findElement(By.xpath("//android.widget.TextView[@text='"+country+"']")).click();
	}
	
	public String getTextFromCountryField() {		
		WebElement searchBox = _driver.findElement(By.id("io.appium.android.apis:id/edit"));

		return searchBox.getText();
	}
}