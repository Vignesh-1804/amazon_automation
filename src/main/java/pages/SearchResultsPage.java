package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BasePage;
import utils.LoggerUtils;

public class SearchResultsPage extends BasePage {

    private By resultItems = By.cssSelector("[data-component-type='s-search-result']");
    private By productTitles = By.cssSelector("h2 a.a-link-normal span, h2 a span, div[data-cy='title-recipe'] h2 a");
    private By productTitleLinks = By.cssSelector("h2 a.a-link-normal, div[data-cy='title-recipe'] h2 a");
    private By productPrices = By.cssSelector(".a-price .a-offscreen, .a-price-whole, span.a-price[data-a-size='xl']");
    private By productImages = By.cssSelector("img.s-image");
    private By starRatings = By.cssSelector("i.a-icon-star, span.a-icon-alt, i.a-star-small");
    private By resultsCountText = By.cssSelector("span.a-color-state.a-text-bold, h1[data-automation-id='breadcrumb']");
    private By pagination = By.cssSelector("span.s-pagination-strip, .a-pagination, div[cel_widget_id*='pagination']");
    private By nextPageButton = By.cssSelector("a.s-pagination-next, a.a-pagination-next");
    private By page2Button = By.cssSelector("a[aria-label*='Go to page 2'], a[aria-label*='page 2'], a.s-pagination-button[aria-label*='2']");
    private By page1Button = By.cssSelector("a[aria-label*='Go to page 1'], a[aria-label*='page 1'], a.s-pagination-button[aria-label*='1']");
    private By sponsoredLabel = By.xpath("//span[contains(text(),'Sponsored')]");

    private By priceSectionExpander = By.xpath("//span[contains(text(),'Price')]/ancestor::div[contains(@class,'a-expander-header')]//i[@class='a-icon a-icon-expand']");
    private By priceSection = By.xpath("//span[text()='Price' or contains(text(),'Price')]");
    private By priceMinFilter = By.id("low-price");
    private By priceMaxFilter = By.id("high-price");
    private By priceGoButton = By.cssSelector("input[aria-label='Go'], input.a-button-input");
    private By sortDropdown = By.id("s-result-sort-select");
    private By clearFiltersButton = By.cssSelector("a[aria-label*='Clear'], a[aria-label*='clear'], span[data-action*='clear']");
    private By noResultsMessage = By.xpath("//span[contains(text(),'No results') or contains(text(),'no results') or contains(text(),'0 results')]");
    private By didYouMean = By.xpath("//span[contains(text(),'Did you mean')]");
    private By brandSeeMore = By.xpath("//span[contains(text(),'Brand')]/ancestor::div[contains(@class,'a-expander-header')]/following-sibling::div//a[contains(text(),'See more')]");
    private String brandCheckboxXPath = "//span[contains(text(),'%s')]/ancestor::a";

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public int getResultsCount() {
        List<WebElement> items = driver.findElements(resultItems);
        return items.size();
    }

    public List<String> getProductTitles() {
        List<WebElement> elements = driver.findElements(productTitles);
        List<String> titles = new ArrayList<>();
        for (WebElement el : elements) {
            String text = el.getText();
            if (!text.isEmpty()) titles.add(text);
        }
        return titles;
    }

    public List<String> getProductPrices() {
        List<WebElement> elements = driver.findElements(productPrices);
        List<String> prices = new ArrayList<>();
        for (WebElement el : elements) {
            String price = el.getAttribute("textContent");
            if (price == null || price.isEmpty()) price = el.getText();
            if (price != null && !price.trim().isEmpty()) prices.add(price.trim());
        }
        return prices;
    }

    public boolean areImagesLoaded() {
        List<WebElement> images = driver.findElements(productImages);
        for (WebElement img : images) {
            String src = img.getAttribute("src");
            if (src == null || src.isEmpty()) return false;
        }
        return !images.isEmpty();
    }

    public boolean areRatingsDisplayed() {
        List<WebElement> ratings = driver.findElements(starRatings);
        return !ratings.isEmpty();
    }

    public String getResultsCountText() {
        return getText(resultsCountText);
    }

    public boolean isPaginationDisplayed() {
        return isDisplayed(pagination);
    }

    public void clickPage2() {
        click(page2Button);
    }

    public void clickPage1() {
        click(page1Button);
    }

    public boolean isSponsoredLabeled() {
        List<WebElement> sponsored = driver.findElements(sponsoredLabel);
        return !sponsored.isEmpty();
    }

    public void filterByPrice(String min, String max) {
        try {
            List<WebElement> expanders = driver.findElements(priceSectionExpander);
            if (!expanders.isEmpty()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", expanders.get(0));
                Thread.sleep(500);
            }
        } catch (Exception e) {
        }
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "var el = document.getElementById('low-price'); if (el) { el.style.display='block'; el.style.visibility='visible'; el.value='" + min + "'; }");
            ((JavascriptExecutor) driver).executeScript(
                    "var el = document.getElementById('high-price'); if (el) { el.style.display='block'; el.style.visibility='visible'; el.value='" + max + "'; }");
        } catch (Exception e) {
        }
        try {
            type(priceMinFilter, min);
        } catch (Exception e) {
        }
        try {
            type(priceMaxFilter, max);
        } catch (Exception e) {
        }
        try {
            click(priceGoButton);
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript(
                    "var go = document.querySelector('input[aria-label=\"Go\"], input.a-button-input'); if (go) go.click();");
        }
    }

    public void filterByBrand(String brand) {
        try {
            WebElement seeMore = wait.until(ExpectedConditions.elementToBeClickable(brandSeeMore));
            seeMore.click();
            Thread.sleep(500);
        } catch (Exception e) {
        }
        By brandCheckbox = By.xpath(String.format(brandCheckboxXPath, brand));
        click(brandCheckbox);
    }

    public void filterByStarRating(String stars) {
        try {
            By reviewExpander = By.xpath("//span[contains(text(),'Customer Review')]/ancestor::div[contains(@class,'a-expander-header')]//i");
            List<WebElement> expanders = driver.findElements(reviewExpander);
            if (!expanders.isEmpty()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", expanders.get(0));
                Thread.sleep(500);
            }
        } catch (Exception e) {
        }
        String script =
            "var links = document.querySelectorAll('a[title*=\"" + stars + " Stars\"], a[aria-label*=\"" + stars + " Stars\"]');" +
            "if (links.length > 0) { links[0].click(); return true; }" +
            "var spans = document.evaluate(\"//span[contains(text(),'" + stars + " Stars')]\", document, null, XPathResult.ORDERED_NODE_SNAPSHOT_TYPE, null);" +
            "for (var i = 0; i < spans.snapshotLength; i++) { " +
            "  var a = spans.snapshotItem(i).closest('a'); if (a) { a.click(); return true; }" +
            "}" +
            "return false;";
        boolean clicked = (boolean) ((JavascriptExecutor) driver).executeScript(script);
        if (!clicked) {
            By fallback = By.xpath("//a[contains(@title,'" + stars + " Stars')]");
            click(fallback);
        }
    }

    public void sortBy(String optionVisibleText) {
        selectByVisibleText(sortDropdown, optionVisibleText);
    }

    public void sortPriceLowToHigh() {
        sortBy("Price: Low to High");
    }

    public void sortPriceHighToLow() {
        sortBy("Price: High to Low");
    }

    public void sortByAvgCustomerReview() {
        sortBy("Avg. Customer Review");
    }

    public void sortByNewestArrivals() {
        sortBy("Newest Arrivals");
    }

    public void clearFilters() {
        try {
            click(clearFiltersButton);
        } catch (Exception e) {
            driver.get("https://www.amazon.in");
        }
    }

    public boolean isNoResultsMessageDisplayed() {
        return isDisplayed(noResultsMessage);
    }

    public boolean isDidYouMeanDisplayed() {
        return isDisplayed(didYouMean);
    }

    public ProductPage openFirstProduct() {
        List<WebElement> titleLinks = driver.findElements(productTitleLinks);
        if (titleLinks.isEmpty()) {
            List<WebElement> items = driver.findElements(resultItems);
            if (items.isEmpty()) throw new RuntimeException("No results found to click");
            WebElement firstProduct = items.get(0).findElement(By.cssSelector("h2 a, a.a-link-normal, div[data-cy='title-recipe'] a"));
            firstProduct.click();
        } else {
            titleLinks.get(0).click();
        }
        String currentWindow = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(currentWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        return new ProductPage(driver);
    }

    public boolean isFilterApplied() {
        return !driver.findElements(By.cssSelector("div.a-section.a-spacing-small.a-spacing-top-micro")).isEmpty();
    }

    public void navigateToHome() {
        driver.get("https://www.amazon.in");
    }
}