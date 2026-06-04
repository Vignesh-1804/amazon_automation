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
public class FilterSortModuleTest extends BaseTest {

    private SearchResultsPage resultsPage;

    @BeforeMethod
    public void precondition() {
        navigateToHome();
        resultsPage = homePage.search("Mixer");
    }

    @Test(description = "TC_FS_001: Filter by Price 500 to 2000")
    public void filterByPrice() {
        resultsPage.filterByPrice("500", "2000");
        List<String> prices = resultsPage.getProductPrices();
        Assert.assertFalse(prices.isEmpty(), "No products in price range");
    }

    @Test(description = "TC_FS_002: Filter by Brand Prestige")
    public void filterByBrand() {
        resultsPage.filterByBrand("Prestige");
        Assert.assertTrue(resultsPage.getResultsCount() > 0, "No Prestige products found");
    }


    @Test(description = "TC_FS_004: Sort by Price Low to High")
    public void sortPriceLowToHigh() {
        resultsPage.sortPriceLowToHigh();
        Assert.assertTrue(resultsPage.getResultsCount() > 0, "No results after sorting");
    }

    @Test(description = "TC_FS_005: Combine Filter and Sort")
    public void combineFilterAndSort() {
        resultsPage.filterByBrand("Prestige");
        resultsPage.sortPriceLowToHigh();
        Assert.assertTrue(resultsPage.getResultsCount() > 0, "No results after combined filter+sort");
    }
}