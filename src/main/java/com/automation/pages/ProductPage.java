package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.List;

public class ProductPage extends BasePage {

    private static final Logger logger = LogManager.getLogger(ProductPage.class);

    @FindBy(id = "productTitle")
    private WebElement productTitle;

    @FindBy(id = "add-to-cart-button")
    private WebElement addToCartButton;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductPageLoaded() {
        logger.info("Checking if product page is loaded");
        try {
            String url   = driver.getCurrentUrl();
            String title = driver.getTitle();
            logger.info("URL   : " + url);
            logger.info("Title : " + title);
            boolean onProductPage = url.contains("/dp/");
            boolean pageLoaded    = title != null && !title.isEmpty();
            logger.info("onProductPage=" + onProductPage + "  pageLoaded=" + pageLoaded);
            return onProductPage && pageLoaded;
        } catch (Exception e) {
            logger.error("Product page load check failed: " + e.getMessage());
            return false;
        }
    }

    public String getProductTitle() {
        logger.info("Getting product title");
        try {
            return waitForElement(productTitle).getText().trim();
        } catch (Exception e) {
            logger.error("Failed to get product title: " + e.getMessage());
            return "";
        }
    }

    public String getProductPrice() {
        logger.info("Getting product price");
        try {
            // Amazon uses different price structures depending on product type —
            // try each selector in order until one returns a non-empty value
            String[] selectors = {
                "span.a-price-whole",
                "#priceblock_ourprice",
                "#price_inside_buybox",
                "#corePrice_desktop span.a-price-whole",
                "span.a-offscreen"
            };
            for (String selector : selectors) {
                List<WebElement> els = driver.findElements(By.cssSelector(selector));
                for (WebElement el : els) {
                    String text = el.getAttribute("textContent");
                    if (text == null) text = el.getText();
                    if (text != null && !text.trim().isEmpty()) {
                        logger.info("Price found via '" + selector + "': " + text.trim());
                        return text.trim();
                    }
                }
            }
            logger.warn("Price not found with any selector — product may be unavailable");
            return "";
        } catch (Exception e) {
            logger.error("Failed to get product price: " + e.getMessage());
            return "";
        }
    }

    public boolean isAddToCartButtonVisible() {
        logger.info("Checking if Add to Cart button is visible");
        try {
            return waitForElement(addToCartButton).isDisplayed();
        } catch (Exception e) {
            logger.warn("Add to Cart button not visible (product may be out of stock)");
            return false;
        }
    }
}
