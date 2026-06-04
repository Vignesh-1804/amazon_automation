package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import listeners.ExtentReportListener;
import listeners.TestListener;
import pages.SearchResultsPage;

@Listeners({TestListener.class, ExtentReportListener.class})
public class NegativeTestsModuleTest extends BaseTest {

    @Test(description = "TC_N_001: Search with Empty Input")
    public void searchWithEmptyInput() {
        navigateToHome();
        SearchResultsPage results = homePage.searchWithClick("");
        Assert.assertTrue(results.getCurrentUrl().contains("amazon.in"),
                "Empty search did not stay on Amazon");
    }

    @Test(description = "TC_N_002: Search with Special Characters")
    public void searchWithSpecialCharacters() {
        navigateToHome();
        SearchResultsPage results = homePage.search("@#$%^&");
        Assert.assertTrue(results.getCurrentUrl().contains("amazon"),
                "Special character search caused crash");
    }

    @Test(description = "TC_N_003: Search Non-Existent Product")
    public void searchNonExistentProduct() {
        navigateToHome();
        SearchResultsPage results = homePage.search("XYZ_NOTEXIST_ABC123");
        Assert.assertTrue(results.getCurrentUrl().contains("amazon"),
                "Non-existent product search caused crash");
    }

    @Test(description = "TC_N_004: Search with SQL Injection Text")
    public void searchWithSqlInjection() {
        navigateToHome();
        SearchResultsPage results = homePage.search("' OR '1'='1");
        Assert.assertTrue(results.getCurrentUrl().contains("amazon"),
                "SQL injection text caused crash");
    }

    @Test(description = "TC_N_005: Search with HTML Tags")
    public void searchWithHtmlTags() {
        navigateToHome();
        SearchResultsPage results = homePage.search("<script>alert(1)</script>");
        Assert.assertTrue(results.getCurrentUrl().contains("amazon"),
                "HTML tag search caused crash");
    }
}