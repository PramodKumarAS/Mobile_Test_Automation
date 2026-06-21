package tests_ApiDemo;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import apiDemoPages.AutoCompletePage;
import apiDemoPages.MainMenuPage;
import apiDemoPages.ViewsPage;
import base.BaseTest;

public class AutoSugesstion_Tests extends BaseTest {

	@Test
	public void verify_autoSuggestions() {
		
		String prefixCountry="In";
		String selectCountry = "India";
		
		MainMenuPage mainMenuPage = new MainMenuPage(driver);
		mainMenuPage.openMenuItem("Views");
		
		ViewsPage viewsPage = new ViewsPage(driver);
		viewsPage.openViewsItem("Auto Complete");
		
		AutoCompletePage autoCompletePage = new AutoCompletePage(driver);
		autoCompletePage.openAutocompleteType("1. Screen Top");
		
		autoCompletePage.setCountryField(prefixCountry);
		List<String> countries=  autoCompletePage.getCountrySuggestions();
		
		for(String country:countries) {
			Assert.assertTrue(country.contains(prefixCountry));
		}
		
		autoCompletePage.selectFromSuggestion(selectCountry);
		
		Assert.assertEquals(autoCompletePage.getTextFromCountryField(), selectCountry,"User not able to select the country from suggestion pop up");	
	}	
}
