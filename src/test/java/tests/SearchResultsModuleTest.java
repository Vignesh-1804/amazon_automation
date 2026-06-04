package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import listeners.ExtentReportListener;
import listeners.TestListener;
import pages.SearchResultsPage;

@Listeners({TestListener.class, ExtentReportListener.class})
public class SearchResultsModuleTest extends BaseTest {

    private SearchResultsPage resultsPage;

    @BeforeMethod
    public void precondition() {
        navigateToHome();
        resultsPage = homePage.search("Mixer");
    }

    @Test(description = "TC_SR_003: Verify Product Images Load")
    public void verifyProductImagesLoad() {
        Assert.assertTrue(resultsPage.areImagesLoaded(), "Some product images are broken");
    }

    @Test(description = "TC_SR_004: Verify Star Ratings Visible")
    public void verifyStarRatingsVisible() {
        Assert.assertTrue(resultsPage.areRatingsDisplayed(), "Star ratings not visible");
    }

    @Test(description = "TC_SR_005: Verify Pagination Links Exist")
    public void verifyPaginationLinksExist() {
        Assert.assertTrue(resultsPage.isPaginationDisplayed(), "Pagination not displayed");
    }
}