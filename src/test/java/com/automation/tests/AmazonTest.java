package com.automation.tests;

import com.automation.pages.HomePage;
import com.automation.pages.SearchResultsPage;
import com.automation.pages.ProductPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AmazonTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(AmazonTest.class);

    private HomePage     homePage;
    private SearchResultsPage resultsPage;
    private ProductPage  productPage;

    /**
     * Test 1: Verify Amazon homepage loads
     */
    @Test(priority = 1, description = "Verify Amazon homepage loads successfully")
    public void testHomePage() {
        logger.info("Starting test: testHomePage");
        homePage = new HomePage(driver);

        Assert.assertTrue(homePage.isSearchBoxVisible(),
                "Search box should be visible on Amazon homepage");

        logger.info("Test passed: Amazon homepage loaded successfully");
    }

    /**
     * Test 2: Verify Amazon page title
     */
    @Test(priority = 2, description = "Verify Amazon page title contains 'Amazon'")
    public void testPageTitle() {
        logger.info("Starting test: testPageTitle");
        homePage = new HomePage(driver);

        String title = homePage.getPageTitle();
        logger.info("Page title: " + title);

        Assert.assertTrue(title.contains("Amazon"),
                "Page title should contain 'Amazon', but was: " + title);

        logger.info("Test passed: Page title is correct — " + title);
    }

    /**
     * Test 3: Verify current URL contains amazon.in
     */
    @Test(priority = 3, description = "Verify current URL contains amazon.in")
    public void testCurrentUrl() {
        logger.info("Starting test: testCurrentUrl");
        homePage = new HomePage(driver);

        String url = homePage.getCurrentUrl();
        logger.info("Current URL: " + url);

        Assert.assertTrue(url.contains("amazon.in"),
                "URL should contain 'amazon.in', but was: " + url);

        logger.info("Test passed: URL is correct");
    }

    /**
     * Test 4: Verify Amazon logo is visible on homepage
     */
    @Test(priority = 4, description = "Verify Amazon logo is visible on homepage")
    public void testAmazonLogo() {
        logger.info("Starting test: testAmazonLogo");
        homePage = new HomePage(driver);

        Assert.assertTrue(homePage.isLogoVisible(),
                "Amazon logo should be visible on the homepage");

        logger.info("Test passed: Amazon logo is visible");
    }

    /**
     * Test 5: Search for 'laptop' and verify results page is displayed
     */
    @Test(priority = 5, description = "Search for 'laptop' and verify results page loads")
    public void testSearchProduct() {
        logger.info("Starting test: testSearchProduct");
        homePage   = new HomePage(driver);
        resultsPage = new SearchResultsPage(driver);

        homePage.searchForProduct("laptop");

        Assert.assertTrue(resultsPage.isSearchResultsDisplayed(),
                "Search results page should be displayed after searching for 'laptop'");

        logger.info("Test passed: Search results page displayed for 'laptop'");
    }

    /**
     * Test 6: Count products in search results (continues from Test 5)
     */
    @Test(priority = 6, dependsOnMethods = {"testSearchProduct"},
          description = "Count products displayed in search results")
    public void testProductCount() {
        logger.info("Starting test: testProductCount");
        resultsPage = new SearchResultsPage(driver);

        int count = resultsPage.getProductCount();
        logger.info("Products found: " + count);

        Assert.assertTrue(count > 0,
                "Search results should show at least one product, but found: " + count);

        logger.info("Test passed: Found " + count + " products in search results");
    }

    /**
     * Test 7: Click first product and verify product page loads (continues from Test 6)
     */
    @Test(priority = 7, dependsOnMethods = {"testProductCount"},
          description = "Click first product and verify product page opens")
    public void testClickFirstProduct() {
        logger.info("Starting test: testClickFirstProduct");
        resultsPage = new SearchResultsPage(driver);
        productPage  = new ProductPage(driver);

        boolean clicked = resultsPage.clickFirstProduct();
        Assert.assertTrue(clicked,
                "Should be able to click the first product in search results");

        Assert.assertTrue(productPage.isProductPageLoaded(),
                "Product detail page should load after clicking a product");

        logger.info("Test passed: Product page loaded successfully");
    }

    /**
     * Test 8: Verify product details — title and price (continues from Test 7)
     * Title must always be present. Price is logged but may be empty for
     * unavailable or third-party products — a warning is raised, not a failure.
     */
    @Test(priority = 8, dependsOnMethods = {"testClickFirstProduct"},
          description = "Verify product title is displayed and price is logged on product page")
    public void testVerifyProductDetails() {
        logger.info("Starting test: testVerifyProductDetails");
        productPage = new ProductPage(driver);

        String title = productPage.getProductTitle();
        String price = productPage.getProductPrice();
        logger.info("Product title : " + title);
        logger.info("Product price : " + (price.isEmpty() ? "(not displayed)" : price));

        Assert.assertFalse(title.isEmpty(),
                "Product title should not be empty on the product page");

        if (price.isEmpty()) {
            logger.warn("Price not displayed — product may be sold by a third party or currently unavailable");
        }

        logger.info("Test passed: Product title='" + title + "'");
    }
}
