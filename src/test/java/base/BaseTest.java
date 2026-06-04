package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import constants.AppConstants;
import pages.HomePage;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.LoggerUtils;

public class BaseTest {

    protected static WebDriver driver;
    protected static HomePage homePage;

    @BeforeSuite
    public void setUp() {
        ConfigReader.init();
        String browser = ConfigReader.getBrowser();
        DriverFactory.setDriver(browser);
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.getUrl());
        homePage = new HomePage(driver);
        LoggerUtils.info("Test suite started - Browser: " + browser);
    }

    @AfterSuite
    public void tearDown() {
        DriverFactory.quitDriver();
        LoggerUtils.info("Test suite ended - Driver quit");
    }

    public void navigateToHome() {
        if (driver == null) {
            driver = DriverFactory.getDriver();
        }
        driver.get(ConfigReader.getUrl());
    }
}