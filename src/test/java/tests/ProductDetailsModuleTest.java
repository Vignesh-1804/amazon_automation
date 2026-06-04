package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import listeners.ExtentReportListener;
import listeners.TestListener;
import pages.ProductPage;
import pages.SearchResultsPage;

@Listeners({TestListener.class, ExtentReportListener.class})
public class ProductDetailsModuleTest extends BaseTest {

    private SearchResultsPage resultsPage;

    @BeforeMethod
    public void precondition() {
        navigateToHome();
        resultsPage = homePage.search("Mixer");
    }

    @Test(description = "TC_PD_001: Open First Product")
    public void openFirstProduct() {
        ProductPage productPage = resultsPage.openFirstProduct();
        Assert.assertTrue(productPage.getProductTitleText().toLowerCase().contains("mixer")
                        || productPage.getProductTitleText().toLowerCase().contains("blender")
                        || productPage.getProductTitleText().toLowerCase().contains("grinder"),
                "Product title does not contain relevant keywords");
    }


    @Test(description = "TC_PD_003: Verify Price on Product Page")
    public void verifyPriceOnProductPage() {
        ProductPage productPage = resultsPage.openFirstProduct();
        Assert.assertTrue(productPage.isPriceDisplayed(), "Price not displayed on product page");
    }

}