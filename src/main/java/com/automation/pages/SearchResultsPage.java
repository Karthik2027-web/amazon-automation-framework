package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.List;

public class SearchResultsPage extends BasePage {

    private static final Logger logger = LogManager.getLogger(SearchResultsPage.class);

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isSearchResultsDisplayed() {
        logger.info("Checking if search results are displayed");
        try {
            String url   = driver.getCurrentUrl();
            String title = driver.getTitle();
            logger.info("URL   : " + url);
            logger.info("Title : " + title);
            boolean onResultsPage = url.contains("s?k=") || url.contains("s/ref=");
            boolean pageLoaded    = title != null && !title.isEmpty();
            logger.info("onResultsPage=" + onResultsPage + "  pageLoaded=" + pageLoaded);
            return onResultsPage && pageLoaded;
        } catch (Exception e) {
            logger.error("Results check failed: " + e.getMessage());
            return false;
        }
    }

    public int getProductCount() {
        logger.info("Counting products in search results");
        try {
            Thread.sleep(2000);
            List<WebElement> products = driver.findElements(
                By.cssSelector("div[data-component-type='s-search-result']"));
            logger.info("Found " + products.size() + " products");
            return products.size();
        } catch (Exception e) {
            logger.error("Product count failed: " + e.getMessage());
            return 0;
        }
    }

    public String getFirstProductTitle() {
        logger.info("Getting title of the first product");
        try {
            Thread.sleep(1000);
            List<WebElement> titles = driver.findElements(
                By.cssSelector("div[data-component-type='s-search-result'] h2 span"));
            if (!titles.isEmpty()) {
                String title = titles.get(0).getText();
                logger.info("First product title: " + title);
                return title;
            }
            return "";
        } catch (Exception e) {
            logger.error("Failed to get first product title: " + e.getMessage());
            return "";
        }
    }

    public boolean clickFirstProduct() {
        logger.info("Navigating to the first product in search results");
        try {
            Thread.sleep(1000);

            // Collect all anchor tags whose href points to a product detail page (/dp/)
            List<WebElement> productLinks = driver.findElements(
                By.cssSelector("a[href*='/dp/']"));

            if (productLinks.isEmpty()) {
                logger.warn("No product /dp/ links found on the results page");
                return false;
            }

            // Find the href of the first visible product link
            String productUrl = null;
            for (WebElement link : productLinks) {
                try {
                    if (link.isDisplayed()) {
                        productUrl = link.getAttribute("href");
                        if (productUrl != null && productUrl.contains("/dp/")) {
                            break;
                        }
                    }
                } catch (Exception ignored) {}
            }

            if (productUrl == null) {
                logger.warn("Could not extract a valid product URL");
                return false;
            }

            // Navigate directly to the product URL — most reliable way on Amazon
            logger.info("Navigating directly to product URL: " + productUrl.split("\\?")[0]);
            driver.navigate().to(productUrl);
            Thread.sleep(3000);
            logger.info("Product page navigation successful");
            return true;

        } catch (Exception e) {
            logger.error("Failed to navigate to first product: " + e.getMessage());
            return false;
        }
    }
}
