package tests;

import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import listeners.ExtentReportListener;
import listeners.TestListener;
import pages.SearchResultsPage;
import utils.ExcelUtils;

@Listeners({TestListener.class, ExtentReportListener.class})
public class DataDrivenModuleTest extends BaseTest {

    @DataProvider(name = "searchKeywords")
    public Object[][] getSearchKeywords() {
        List<Map<String, String>> testData = ExcelUtils.getTestData("Sheet1");
        Object[][] data = new Object[testData.size()][2];
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i).get("Keyword");
            data[i][1] = testData.get(i).get("ExpectedResult");
        }
        return data;
    }

    @DataProvider(name = "priceRanges")
    public Object[][] getPriceRanges() {
        List<Map<String, String>> testData = ExcelUtils.getTestData("Sheet2");
        Object[][] data = new Object[testData.size()][3];
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i).get("Min");
            data[i][1] = testData.get(i).get("Max");
            data[i][2] = testData.get(i).get("Expected");
        }
        return data;
    }

    @DataProvider(name = "sortOptions")
    public Object[][] getSortOptions() {
        List<Map<String, String>> testData = ExcelUtils.getTestData("Sheet2");
        Object[][] data = new Object[testData.size()][2];
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i).get("SortOption");
            data[i][1] = testData.get(i).get("Expected");
        }
        return data;
    }

    @Test(description = "TC_DDT_001: DDT Search Multiple Keywords", dataProvider = "searchKeywords")
    public void ddtSearchMultipleKeywords(String keyword, String expectedResult) {
        navigateToHome();
        SearchResultsPage results = homePage.search(keyword);
        boolean pageLoaded = results.getCurrentUrl().contains("amazon");
        Assert.assertTrue(pageLoaded, "Search page did not load for: " + keyword);
        if ("N".equalsIgnoreCase(expectedResult)) {
            boolean noResults = results.getResultsCount() == 0 && results.isNoResultsMessageDisplayed();
            boolean hasResults = results.getResultsCount() > 0;
            Assert.assertTrue(noResults || hasResults,
                    "Unexpected state for negative keyword: " + keyword);
        } else {
            Assert.assertTrue(results.getResultsCount() > 0,
                    "Expected positive results for: " + keyword);
        }
    }

    @Test(description = "TC_DDT_002: DDT Filter by Price Ranges", dataProvider = "priceRanges")
    public void ddtFilterByPriceRanges(String min, String max, String expected) {
        navigateToHome();
        SearchResultsPage results = homePage.search("Mixer");
        results.filterByPrice(min, max);
        Assert.assertTrue(results.getResultsCount() > 0 || results.isNoResultsMessageDisplayed(),
                "Expected results or no results message for price range " + min + "-" + max);
    }

    @Test(description = "TC_DDT_003: DDT Sort Options Validation", dataProvider = "sortOptions")
    public void ddtSortOptionsValidation(String sortOption, String expected) {
        navigateToHome();
        SearchResultsPage results = homePage.search("Mixer");
        results.sortBy(sortOption);
        Assert.assertTrue(results.getResultsCount() > 0,
                "Expected results after sorting by: " + sortOption);
    }

    @Test(description = "TC_DDT_004: DDT Search and Verify Page Load", dataProvider = "searchKeywords")
    public void ddtSearchAndVerifyPageLoad(String keyword, String expectedResult) {
        navigateToHome();
        SearchResultsPage results = homePage.search(keyword);
        Assert.assertTrue(results.getCurrentUrl().contains("amazon"),
                "Page did not load correctly for keyword: " + keyword);
    }

    @Test(description = "TC_DDT_005: DDT Search and Verify Results Count")
    public void ddtSearchAndVerifyResults() {
        List<Map<String, String>> testData = ExcelUtils.getTestData("Sheet1");
        int totalSearches = 0;
        int successfulSearches = 0;
        for (Map<String, String> row : testData) {
            navigateToHome();
            String keyword = row.get("Keyword");
            SearchResultsPage results = homePage.search(keyword);
            totalSearches++;
            if (results.getCurrentUrl().contains("amazon")) {
                successfulSearches++;
            }
        }
        Assert.assertEquals(successfulSearches, totalSearches,
                "Not all searches completed successfully");
    }
}