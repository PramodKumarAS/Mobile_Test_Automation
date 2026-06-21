package apiDemoPages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import myDemoPages.BasePage;

public class DateWidgetPage extends BasePage {
	AndroidDriver _driver;
	
	public DateWidgetPage(AndroidDriver driver) {
		super(driver);
		this._driver=driver;
	}
	
	public void ChooseTypeOfWidget(String type) {
		_driver.findElement(AppiumBy.accessibilityId("1. "+type+"")).click();
	}
	
	public void ChooseTypeOfUpdate(String option) {
		_driver.findElement(AppiumBy.accessibilityId("change the "+option+"")).click();
	}
	
	public void selectTheDate(LocalDate date) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
		String formattedDate = date.format(formatter);
		
		_driver.findElement(AppiumBy.accessibilityId(formattedDate)).click();
		_driver.findElement(By.xpath("//android.widget.Button[@text='OK']")).click();
	}
	
	public String getTheSelectedDate() {
		return _driver.findElement(By.id("io.appium.android.apis:id/dateDisplay")).getText();
	}
}