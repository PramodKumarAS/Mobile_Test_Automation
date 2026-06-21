package tests_MyDemo;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import myDemoPages.HomePage;
import myDemoPages.WebViewPage;

public class WebView_Tests extends BaseTest {
	
	@Test
	public void web_Tests() throws IOException, InterruptedException {
		
		HomePage homePage = new HomePage(driver);
		homePage.openWebView();
		
		WebViewPage webviewPage = new WebViewPage(driver);
		webviewPage.openWebSite("https://www.google.com");
		
		driver.context("WEBVIEW_com.saucelabs.mydemoapp.rn");
		
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("W3Schools HTML input",Keys.ENTER);
		driver.findElement(By.xpath("(//*[normalize-space(text())='HTML input tag'])[1]/ancestor::a")).click();
		
		Assert.assertEquals(driver.findElement(By.xpath("//h1[@class='with-bookmark']")).isDisplayed(),true);
				
		driver.context("NATIVE_APP");
		
		homePage.openLoginPage();
	}
}