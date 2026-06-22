package base;

import java.io.IOException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.appium.java_client.android.AndroidDriver;
import utils.ServerAndDriver_Setup;

public class BaseTest {

    protected AndroidDriver driver;
    protected ServerAndDriver_Setup serverDriverSetup;

    @BeforeSuite
    @Parameters("typeOfRun")
    public void beforeSuite(@Optional("local") String typeOfRun) throws IOException {
        if (typeOfRun.equalsIgnoreCase("local")) {
            serverDriverSetup = new ServerAndDriver_Setup();
            serverDriverSetup.localServerStart();
        }        
    }

    @BeforeClass
    @Parameters("typeOfRun")
    public void beforeClass(@Optional("local") String typeOfRun) throws Exception {

        // Create setup object only once if it was already created in BeforeSuite
        if (serverDriverSetup == null) {
            serverDriverSetup = new ServerAndDriver_Setup();
        }

        if (typeOfRun.equalsIgnoreCase("local")) {

            driver = serverDriverSetup.localDriverSetup();

        } else if (typeOfRun.equalsIgnoreCase("browserstack")) {

            driver = serverDriverSetup.browserStackStart();

        } else {
            throw new IllegalArgumentException(
                "Invalid typeOfRun: " + typeOfRun +
                ". Allowed values: local, browserstack"
            );
        }
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() throws IOException {

        // Stop local Appium server only for local execution
        if (serverDriverSetup != null) {
            serverDriverSetup.localServerStop();
        }
    }
}