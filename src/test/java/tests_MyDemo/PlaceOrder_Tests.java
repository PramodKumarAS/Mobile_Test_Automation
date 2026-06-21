package tests_MyDemo;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;

import base.BaseTest;
import myDemoPages.*;
import utils.ConfigReader;

public class PlaceOrder_Tests extends BaseTest {

	private HomePage homePage;
	private LoginPage loginPage;
	private ProductDetailsPage productDetailsPage;
	private MyCartsPage myCartsPage;
	private CheckoutPage checkoutPage;
	
	@BeforeMethod
	public void beforeMethod() throws IOException {
		homePage = new HomePage(driver);
		loginPage = new LoginPage(driver);
		productDetailsPage = new ProductDetailsPage(driver);
		myCartsPage = new MyCartsPage(driver);
		checkoutPage = new CheckoutPage(driver);
		
		homePage.openLoginPage();
		
		JsonNode jsonData = ConfigReader.getDataFromJson("loginData.json"); 
		String userName = jsonData.get("userName").asText();
		String password = jsonData.get("password").asText();
		loginPage.loginToApp(userName, password);
	}
	
	@Test(description="Verify user is able to order a product",priority=1)
	public void verify_user_Able_To_OrderProduct() {
		
		String productName = "Sauce Labs Onesie";
		String fullName = "Rebecca Winter";
		String address1 = "Madnorly 112";
		String address2 = "Entrance 1";
		String city     = "Truro";
		String state    = "Cornwall";
		String zipcode  = "89750";
		String country  = "United Kingdom";
		String cardNumber = "4242 4242 4242 4242";
		String expDate  = "03/29";
		String cvv      = "123";

		String productPriceInHomePage = homePage.getTheProductPrice(productName);
		homePage.openProductItem(productName);
				
		String productPriceInProductDetailPage = productDetailsPage.getTheProductPrice(productName);
		productDetailsPage.addToCarts();
		
		homePage.openMyCarts();
		String productPriceInMyCartsPage = myCartsPage.getTheProductPrice(productName);
		
		Assert.assertEquals(productPriceInProductDetailPage,productPriceInHomePage,"Product Price is either not displaying or not matching matching in Product Details page");
		Assert.assertEquals(productPriceInMyCartsPage,productPriceInHomePage,"Product Price is either not displaying or not matching matching in My Carts page");
		Assert.assertEquals(myCartsPage.isAddedItemVisible(productName),true,"Added Item is not visible in the My Carts");
		
		productDetailsPage.proceedToCheckout();
		checkoutPage.fillShippingDetails(fullName, address1, address2, city, state, zipcode, country);
		checkoutPage.makePayment(fullName, cardNumber, expDate, cvv);
		
		Assert.assertEquals(checkoutPage.getShippingAddress().get("fullname"), fullName);
		Assert.assertEquals(checkoutPage.getShippingAddress().get("address"), address1+", "+address2);
		Assert.assertEquals(checkoutPage.getShippingAddress().get("cityState"), city+", "+state);
		Assert.assertEquals(checkoutPage.getShippingAddress().get("country"), country+", "+zipcode);
		
		Assert.assertEquals(checkoutPage.getPaymentMethodDetails().get("fullName"), fullName);
		Assert.assertEquals(checkoutPage.getPaymentMethodDetails().get("cardNumber"), cardNumber);
		Assert.assertEquals(checkoutPage.getPaymentMethodDetails().get("expDate"), "Exp: "+expDate);
		
		double shippingFees = Double.parseDouble(checkoutPage.getShippingfees().substring(1));
		
		//Product Price + Shipping fees included
		double totalBilledAmount = Double.parseDouble(checkoutPage.getTotalBilledAmount().substring(1));	
		Assert.assertEquals(Double.parseDouble(productPriceInHomePage.substring(1))+shippingFees, totalBilledAmount,"Billed amount is not matching");
		
		checkoutPage.placeOrder();		
		Assert.assertEquals(checkoutPage.isCheckoutCompleted(), true,"Order is not placed!");	
	}
}