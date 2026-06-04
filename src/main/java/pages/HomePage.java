package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BasePage;
import utils.LoggerUtils;

public class HomePage extends BasePage {

    private By searchBox = By.id("twotabsearchtextbox");
    private By searchButton = By.id("nav-search-submit-button");
    private By amazonLogo = By.id("nav-logo-sprites");
    private By categoryDropdown = By.id("searchDropdownBox");
    private By autocompleteSuggestions = By.cssSelector("div.autocomplete-results-container, .nav-autocomplete-results-container");
    private By cartIcon = By.id("nav-cart-count-container");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLogoDisplayed() {
        return isDisplayed(amazonLogo);
    }

    public String getHomePageTitle() {
        return getPageTitle();
    }

    public void enterSearchText(String text) {
        type(searchBox, text);
    }

    public SearchResultsPage clickSearch() {
        click(searchButton);
        return new SearchResultsPage(driver);
    }

    public SearchResultsPage search(String text) {
        typeAndEnter(searchBox, text);
        LoggerUtils.info("Searched for: " + text);
        return new SearchResultsPage(driver);
    }

    public SearchResultsPage searchWithClick(String text) {
        type(searchBox, text);
        return clickSearch();
    }

    public SearchResultsPage searchFromCategory(String category, String text) {
        if (isDisplayed(categoryDropdown)) {
            selectByVisibleText(categoryDropdown, category);
        }
        type(searchBox, text);
        return clickSearch();
    }

    public boolean areAutocompleteSuggestionsDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(autocompleteSuggestions));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void selectCategory(String category) {
        selectByVisibleText(categoryDropdown, category);
    }

    public boolean isSearchBoxDisplayed() {
        return isDisplayed(searchBox);
    }

    public String getSearchBoxPlaceholder() {
        return getAttribute(searchBox, "placeholder");
    }

    public int getCartCount() {
        WebElement cart = wait.until(ExpectedConditions.visibilityOfElementLocated(cartIcon));
        String count = cart.getText();
        if (count.isEmpty()) return 0;
        return Integer.parseInt(count);
    }
}