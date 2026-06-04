package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import listeners.ExtentReportListener;
import listeners.TestListener;
import pages.SearchResultsPage;

@Listeners({TestListener.class, ExtentReportListener.class})
public class SearchModuleTest extends BaseTest {

    @Test(description = "TC_S_001: Verify Amazon Home Page Loads")
    public void verifyHomePageLoads() {
        Assert.assertTrue(homePage.isLogoDisplayed(), "Amazon logo is not displayed");
        Assert.assertTrue(homePage.getHomePageTitle().contains("Amazon"),
                "Page title does not contain 'Amazon'");
    }

    @Test(description = "TC_S_002: Search Mixer via Click", dependsOnMethods = "verifyHomePageLoads")
    public void searchMixerViaClick() {
        SearchResultsPage results = homePage.searchWithClick("Mixer");
        Assert.assertTrue(results.getResultsCount() > 0, "No results displayed after search");
    }

    @Test(description = "TC_S_003: Search Mixer via Enter Key", dependsOnMethods = "verifyHomePageLoads")
    public void searchMixerViaEnter() {
        navigateToHome();
        SearchResultsPage results = homePage.search("Mixer");
        Assert.assertTrue(results.getResultsCount() > 0, "No results displayed after search");
    }

    @Test(description = "TC_S_004: Verify URL after Search", dependsOnMethods = "searchMixerViaClick")
    public void verifyUrlAfterSearch() {
        Assert.assertTrue(homePage.getCurrentUrl().contains("k=Mixer") || homePage.getCurrentUrl().contains("field-keywords=Mixer"),
                "URL does not contain search keyword");
    }

    @Test(description = "TC_S_005: Verify Page Title after Search", dependsOnMethods = "searchMixerViaClick")
    public void verifyPageTitleAfterSearch() {
        Assert.assertTrue(homePage.getPageTitle().contains("Mixer"),
                "Page title does not contain 'Mixer'");
    }
}