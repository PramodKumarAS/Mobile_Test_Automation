package tests_ApiDemo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.Test;

import apiDemoPages.DateWidgetPage;
import apiDemoPages.MainMenuPage;
import apiDemoPages.ViewsPage;
import base.BaseTest;

public class DateHandler_Tests extends BaseTest {

	@Test
	public void dateHandler_Test() {
		MainMenuPage mainMenuPage = new MainMenuPage(driver);
		mainMenuPage.openMenuItem("Views");
		
		ViewsPage viewsPage = new ViewsPage(driver);
		viewsPage.openViewsItem("Date Widgets");
		
		DateWidgetPage dateWidgetPage = new DateWidgetPage(driver);
		dateWidgetPage.ChooseTypeOfWidget("Dialog");
		dateWidgetPage.ChooseTypeOfUpdate("date");
		
		//Select 7 Days later from today
		LocalDate date = LocalDate.now().plusDays(7);
		
		dateWidgetPage.selectTheDate(date);
		
		String selectedDate = dateWidgetPage.getTheSelectedDate();
		String selectedDateFormat = selectedDate.split(" ")[0];
		
		//6-21-2026
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M-d-yyyy");
		
		LocalDate dateSelected = LocalDate.parse(selectedDateFormat,formatter);
		
		Assert.assertEquals(dateSelected, date);
		
	}
}
