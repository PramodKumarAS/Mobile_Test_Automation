package tests_MyDemo;


import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;

import base.BaseTest;
import myDemoPages.HomePage;
import myDemoPages.LoginPage;
import utils.ConfigReader;

public class UserLogin_Tests extends BaseTest {
	
	HomePage homePage ;
	LoginPage loginPage;
	
	@BeforeMethod
	public void beforeMethod() {
		homePage = new HomePage(driver);
		loginPage = new LoginPage(driver);
	}
	
	@Test(description= "Verify user is able to login",priority=1)
	public void verify_User_login() throws IOException {
		
		homePage.openLoginPage();
		
		JsonNode jsonData = ConfigReader.getDataFromJson("loginData.json"); 
		String userName = jsonData.get("userName").asText();
		String password = jsonData.get("password").asText();
		loginPage.loginToApp(userName, password);
			
		Assert.assertEquals(homePage.isProductScreenVisible(),true,"Either Login is not worked! or Product screen is not visible");	
	}
}