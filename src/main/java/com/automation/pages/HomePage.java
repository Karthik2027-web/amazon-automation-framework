package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HomePage extends BasePage {

    private static final Logger logger = LogManager.getLogger(HomePage.class);

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;

    @FindBy(id = "nav-logo-sprites")
    private WebElement amazonLogo;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isSearchBoxVisible() {
        logger.info("Checking if search box is visible");
        try {
            return waitForElement(searchBox).isDisplayed();
        } catch (Exception e) {
            logger.error("Search box not visible: " + e.getMessage());
            return false;
        }
    }

    public boolean isLogoVisible() {
        logger.info("Checking if Amazon logo is visible");
        try {
            return waitForElement(amazonLogo).isDisplayed();
        } catch (Exception e) {
            logger.error("Amazon logo not visible: " + e.getMessage());
            return false;
        }
    }

    public void searchForProduct(String keyword) {
        logger.info("Searching for product: " + keyword);
        sendText(searchBox, keyword);
        clickElement(searchButton);
    }
}
