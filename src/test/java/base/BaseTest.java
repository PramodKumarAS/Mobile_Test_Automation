package base;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import utils.ConfigReader;

public class BaseTest {

	public static AppiumDriverLocalService service;
	public AndroidDriver driver ;
	public static final Logger log = LogManager.getLogger(BaseTest.class); 
	public static Properties appiumServerProperties;
	
	@BeforeSuite
	@Parameters("deviceProfile")
	public void beforeSuite(@Optional("REAL") String deviceProfile) throws URISyntaxException, IOException {
		appiumServerProperties = ConfigReader.getDataFromProperties("appiumServer.properties");
		
		service = new AppiumServiceBuilder()
				.withAppiumJS(new File(appiumServerProperties.getProperty("AppiumJS")))
				.withIPAddress(appiumServerProperties.getProperty("IPAddress"))
				.usingPort(Integer.parseInt(appiumServerProperties.getProperty("Port")))
				.build();

		log.info("Launching Appium Server");
		service.start();	
	}
	
	@BeforeClass
	@Parameters("deviceProfile")
	public void beforeClass(@Optional("REAL") String deviceProfile) {
		UiAutomator2Options options = new UiAutomator2Options();
		 options.setPlatformName(appiumServerProperties.getProperty("PlatformName"));
		 options.setAutomationName(appiumServerProperties.getProperty("AutomationName"));
		 options.setDeviceName(ConfigReader.get(deviceProfile + "_DEVICE_NAME" ));
		 options.setUdid(ConfigReader.get(deviceProfile + "_UDID" ));
		 options.setCapability("appium:chromedriverExecutable","C:\\SDET\\chromedrivers\\chromedriver.exe");
		 options.setCapability("appium:enableMultiWindows", true); 
		 String appPath = Path.of(System.getProperty("user.dir"),"src","test","resources","apk",appiumServerProperties.getProperty("App2")).toString();
		 options.setApp(appPath);		 
		 options.setSystemPort(Integer.parseInt(ConfigReader.get(deviceProfile + "_SYSTEM_PORT" )));
		log.info("Starting Android Session");
	    driver = new AndroidDriver(service.getUrl(), options);
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    
       log.info("================================================");
       log.info("EXECUTION START : {}", LocalDateTime.now());
       log.info("================================================");	    		
	}
	
	@AfterClass
	public void afterClass() {
		if(driver!=null) {
			driver.quit();			
		}		
	}
	
	@AfterSuite
	public void afterSuite() {	
		if(service!=null && service.isRunning()) {
			service.stop();			
		}
	}
}