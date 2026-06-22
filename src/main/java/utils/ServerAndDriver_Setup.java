package utils;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Properties;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class ServerAndDriver_Setup {

	private static Properties appiumServerProperties;
	private static AppiumDriverLocalService service ;
	
	public void localServerStart() throws IOException {
		appiumServerProperties = ConfigReader.getDataFromProperties("appiumServer.properties");
		
		service = new AppiumServiceBuilder()
				.withAppiumJS(new File(appiumServerProperties.getProperty("AppiumJS")))
				.withIPAddress(appiumServerProperties.getProperty("IPAddress"))
				.usingPort(Integer.parseInt(appiumServerProperties.getProperty("Port")))
				.build();

		service.start();	
	}
	
	public void localServerStop() throws IOException {		
		service.stop();	
	}
	
	public AndroidDriver localDriverSetup() {
		UiAutomator2Options options = new UiAutomator2Options();
		 options.setPlatformName(appiumServerProperties.getProperty("PlatformName"));
		 options.setAutomationName(appiumServerProperties.getProperty("AutomationName"));
		 options.setDeviceName(appiumServerProperties.getProperty("DEVICE_NAME" ));
		 options.setUdid(appiumServerProperties.getProperty("UDID" ));
		 options.setCapability("appium:chromedriverExecutable","C:\\SDET\\chromedrivers\\chromedriver.exe");
		 options.setCapability("appium:enableMultiWindows", true); 
		 String appPath = Path.of(System.getProperty("user.dir"),"src","test","resources","apk",appiumServerProperties.getProperty("App2")).toString();
		 options.setApp(appPath);		 
		 options.setSystemPort(Integer.parseInt(appiumServerProperties.getProperty("SYSTEM_PORT" )));
	   
		 AndroidDriver driver = new AndroidDriver(service.getUrl(), options);
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));	
	     
	     return driver;
	}
	
	public AndroidDriver browserStackStart() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setAutoGrantPermissions(true);   
        
        AndroidDriver driver = new AndroidDriver(new URL("https://hub-cloud.browserstack.com/wd/hub"), options);
        
        return driver;
	}
}
