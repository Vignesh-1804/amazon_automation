package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BasePage;
import utils.LoggerUtils;

public class ProductPage extends BasePage {

    private By productTitle = By.id("productTitle");
    private By productTitleFallback = By.cssSelector("h1 span, #title span, span#productTitle");
    private By productPrice = By.cssSelector("span.a-price-whole");
    private By productPriceWhole = By.cssSelector(".a-price .a-offscreen, .a-price-whole");
    private By addToCartButton = By.id("add-to-cart-button");
    private By addToCartButtonFallback = By.cssSelector("input[name='submit.add-to-cart'], input[aria-label='Add to Cart'], #add-to-cart-button-ubb, button[name='submit.add-to-cart'], span[data-feature-name='addToCart'] input, #desktop_qualifiedBuyBox input[name='submit.add-to-cart']");
    private By buyNowButton = By.id("buy-now-button");
    private By productImagesGallery = By.cssSelector("#altImages img, #imgTagWrapperId img, li.image img, div.imgTagWrapper img");
    private By productDescription = By.cssSelector("#productDescription, #feature-bullets, div[data-csa-c-content-id*='description']");
    private By customerReviewsSection = By.cssSelector("#customer-reviews_feature_div, #reviews-medley-footer, div[data-hook='cr-filter-info']");
    private By breadcrumb = By.cssSelector("#wayfinding-breadcrumbs_container, #breadcrumb, ul.a-unordered-list");
    private By backToResultsLink = By.xpath("//a[contains(text(),'Back to results')]");
    private By priceSymbol = By.cssSelector("span.a-price-symbol");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getProductTitleText() {
        try {
            return getText(productTitle);
        } catch (Exception e) {
            try {
                return getText(productTitleFallback);
            } catch (Exception e2) {
                WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("productTitle")));
                return el.getAttribute("textContent").trim();
            }
        }
    }

    public String getProductPrice() {
        try {
            WebElement priceElement = driver.findElement(productPrice);
            String price = priceElement.getText();
            return price;
        } catch (Exception e) {
            List<WebElement> prices = driver.findElements(productPriceWhole);
            if (!prices.isEmpty()) {
                return prices.get(0).getText();
            }
            return "";
        }
    }

    public boolean isAddToCartButtonDisplayed() {
        try {
            return isDisplayed(addToCartButton);
        } catch (Exception e) {
            try {
                return isDisplayed(addToCartButtonFallback);
            } catch (Exception e2) {
                try {
                    Thread.sleep(2000);
                } catch (Exception ex) {
                }
                return (boolean) ((JavascriptExecutor) driver).executeScript(
                    "var btn = document.getElementById('add-to-cart-button') || " +
                    "document.querySelector('input[name=\"submit.add-to-cart\"]') || " +
                    "document.querySelector('button[name=\"submit.add-to-cart\"]') || " +
                    "document.querySelector('input[aria-label=\"Add to Cart\"]'); " +
                    "return btn !== null && btn !== undefined;");
            }
        }
    }

    public boolean isBuyNowButtonDisplayed() {
        return isDisplayed(buyNowButton);
    }

    public boolean areProductImagesLoaded() {
        try {
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 300);");
            Thread.sleep(500);
        } catch (Exception e) {
        }
        List<WebElement> images = driver.findElements(productImagesGallery);
        for (WebElement img : images) {
            String src = img.getAttribute("src");
            if (src == null || src.isEmpty()) {
                src = img.getAttribute("data-a-dynamic-image");
            }
            if (src == null || src.isEmpty()) return false;
        }
        return !images.isEmpty();
    }

    public boolean isDescriptionDisplayed() {
        return isDisplayed(productDescription);
    }

    public boolean isCustomerReviewsDisplayed() {
        return isDisplayed(customerReviewsSection);
    }

    public boolean isBreadcrumbDisplayed() {
        return isDisplayed(breadcrumb);
    }

    public String getBreadcrumbText() {
        try {
            return getText(breadcrumb);
        } catch (Exception e) {
            return "";
        }
    }

    public boolean doesTitleContain(String keyword) {
        return getProductTitleText().toLowerCase().contains(keyword.toLowerCase());
    }

    public void clickAddToCart() {
        try {
            click(addToCartButton);
        } catch (Exception e) {
            click(addToCartButtonFallback);
        }
    }

    public void navigateBackToResults() {
        navigateBack();
    }

    public boolean isPriceDisplayed() {
        return isDisplayed(productPrice) || isDisplayed(productPriceWhole) || isDisplayed(priceSymbol);
    }
}