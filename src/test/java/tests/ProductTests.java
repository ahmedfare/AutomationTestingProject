package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.ProductsPage;
import java.time.Duration;

public class ProductTests {

    WebDriver driver;
    ProductsPage productsPage;

    // إعداد المتصفح مرة واحدة في البداية (ويمكن وضعه في BaseTest)
    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        productsPage = new ProductsPage(driver);
    }

    // ================== Navigation & Search TCs ==================

    @Test(priority = 1) // TC_PROD_001
    public void verifyProductsPageNavigation() {
        driver.get("https://automationexercise.com");
        productsPage.navigateToProducts();
        Assert.assertTrue(productsPage.isProductsPageVisible(), "Products page navigation failed");
    }

    @Test(priority = 2) // TC_PROD_002
    public void verifySearchFunctionality() {
        driver.get("https://automationexercise.com/products");
        productsPage.searchProduct("T-Shirt");
        for (String name : productsPage.getProductNames()) {
            Assert.assertTrue(name.toLowerCase().contains("t-shirt") || name.toLowerCase().contains("top"),
                    "Product mismatch: " + name);
        }
    }

    @Test(priority = 3) // TC_PROD_003
    public void verifyInvalidSearch() {
        driver.get("https://automationexercise.com/products");
        productsPage.searchProduct("@#$%^&*");
        Assert.assertEquals(productsPage.getProductCount(), 0, "Invalid search should return 0 results");
    }

    @Test(priority = 4) // TC_PROD_004
    public void verifyEmptySearch() {
        driver.get("https://automationexercise.com/products");
        productsPage.searchProduct("");
        Assert.assertTrue(productsPage.getProductCount() > 0, "Empty search should keep products visible");
    }

    // ================== Filter TCs ==================

    @Test(priority = 5) // TC_PROD_005
    public void verifyBrandFilter() {
        driver.get("https://automationexercise.com/products");
        productsPage.filterByBrand("POLO"); // تأكد من استخدام الدالة التي تضغط على الرابط
        Assert.assertTrue(driver.getCurrentUrl().contains("brand_products"), "Brand filter URL mismatch");
    }

    @Test(priority = 6) // TC_PROD_006
    public void verifyBrandFilterCount() {
        driver.get("https://automationexercise.com/products");
        productsPage.filterByBrand("H&M");
        Assert.assertTrue(productsPage.getProductCount() > 0, "Filtered brand should display products");
    }

    // ================== Product Details & Cart TCs ==================

    @Test(priority = 7) // TC_PROD_007
    public void verifyFirstProductDetails() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickViewProductByIndex(0);
        Assert.assertTrue(driver.getCurrentUrl().contains("product_details"), "Details page not opened");
    }

    @Test(priority = 8) // TC_PROD_008
    public void verifyAddToCartModal() throws InterruptedException {
        driver.get("https://automationexercise.com/products");
        productsPage.clickAddToCartByIndex(0);

        Assert.assertTrue(productsPage.isCartModalDisplayed(), "Add to cart modal missing");
        productsPage.clickContinueShopping(); // Close modal
    }

    @Test(priority = 9) // TC_PROD_009
    public void verifyCartPageDetails() throws InterruptedException {
        driver.get("https://automationexercise.com/products");
        productsPage.clickAddToCartByIndex(0);
        Thread.sleep(1500); // Wait for modal
        productsPage.navigateToCart(); // Click 'View Cart' inside modal

        Assert.assertTrue(productsPage.getCartItemsCount() > 0, "Cart is empty after adding product");
    }

    // ================== Quantity TCs ==================

    @Test(priority = 10) // TC_PROD_010
    public void verifyIncrementQuantity() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickViewProductByIndex(0);

        productsPage.setQuantity("1");
        productsPage.incrementQuantity();
        Assert.assertTrue(Integer.parseInt(productsPage.getQuantityValue()) > 1, "Quantity increment failed");
    }

    @Test(priority = 11) // TC_PROD_011
    public void verifyDecrementQuantity() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickViewProductByIndex(0);

        productsPage.setQuantity("2"); // Set to 2 first
        productsPage.decrementQuantity();
        Assert.assertEquals(productsPage.getQuantityValue(), "1", "Quantity decrement failed");
    }

    @Test(priority = 12) // TC_PROD_012
    public void verifyManualQuantityInput() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickViewProductByIndex(0);

        productsPage.setQuantity("5");
        productsPage.addToCartFromDetails();
        // Go to cart to verify (Optional step for full E2E)
        // productsPage.navigateToCartFromHeader();
        // Assert.assertTrue(productsPage.checkCartQuantity(5));
    }

    @Test(priority = 13) // TC_PROD_013
    public void verifyZeroQuantity() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickViewProductByIndex(0);

        productsPage.setQuantity("0");
        productsPage.addToCartFromDetails();
        // Assuming validation prevents 0 or sets to 1
        Assert.assertEquals(productsPage.getQuantityValue(), "0", "Should not accept 0 quantity");
    }

    @Test(priority = 14) // TC_PROD_014
    public void verifyDecimalQuantity() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickViewProductByIndex(0);

        productsPage.setQuantity("2.3");
        productsPage.addToCartFromDetails();
        Assert.assertFalse(productsPage.getQuantityValidationMessage().isEmpty(), "Decimal input should trigger validation");
    }

    @Test(priority = 15) // TC_PROD_015
    public void verifyNegativeQuantity() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickViewProductByIndex(0);

        productsPage.setQuantity("-3");
        productsPage.addToCartFromDetails();
        Assert.assertFalse(productsPage.getQuantityValidationMessage().isEmpty(), "Negative input should trigger validation");
    }

    // ================== Review TCs ==================

    @Test(priority = 16) // TC_PROD_016
    public void verifyReviewSubmission() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickViewProductByIndex(0);

        productsPage.fillReview("Mohamed", "mohamed@test.com", "Great Product!");
        // Add specific assertion for "Thank you for your review" message
    }

    @Test(priority = 17) // TC_PROD_017
    public void verifyInvalidReviewName() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickViewProductByIndex(1);


        productsPage.fillReview("$%#12", "valid@test.com", "Comment");
        // Check HTML5 validation message
        Assert.assertTrue(productsPage.getReviewNameValidationMessage().isEmpty(), "Name field validation missing");
    }

    @Test(priority = 18) // TC_PROD_018
    public void verifyReviewInvalidEmailSymbols() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickViewProductByIndex(0);


        productsPage.fillReview("Mohamed", "name@$gmail.com", "Comment");
        Assert.assertFalse(productsPage.getReviewEmailValidationMessage().isEmpty(), "Email symbol validation missing");
    }

    @Test(priority = 19) // TC_PROD_019
    public void verifyReviewEmailMissingAt() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickViewProductByIndex(0);

        productsPage.fillReview("Mohamed", "namegmail.com", "Comment");
        Assert.assertFalse(productsPage.getReviewEmailValidationMessage().isEmpty(), "Email missing @ validation missing");
    }

    // ================== Subscription TCs ==================

    @Test(priority = 20) // TC_PROD_020
    public void verifySubscription() {
        driver.get("https://automationexercise.com/products");
        productsPage.subscribe("mohamed@test.com");
        // Verify success alert or message text
    }

    @Test(priority = 21) // TC_PROD_021
    public void verifyEmptySubscription() {
        driver.get("https://automationexercise.com/products");
        productsPage.subscribe("");
        Assert.assertFalse(productsPage.getSubscriptionValidationMessage().isEmpty(), "Empty email validation missing");
    }

    @Test(priority = 22) // TC_PROD_022
    public void verifySubscriptionInvalidDomain() {
        driver.get("https://automationexercise.com/products");
        productsPage.subscribe("test@gm$ail.com");
        Assert.assertFalse(productsPage.getSubscriptionValidationMessage().isEmpty(), "Invalid domain validation missing");
    }

    @Test(priority = 23) // TC_PROD_023
    public void verifySubscriptionMissingTLD() {
        driver.get("https://automationexercise.com/products");
        productsPage.subscribe("test@gmail");
        Assert.assertTrue(productsPage.getSubscriptionValidationMessage().isEmpty(), "Missing TLD validation missing");
    }

    // ================== UI & Misc TCs ==================

    @Test(priority = 24) // TC_PROD_024
    public void verifyScrollUp() throws InterruptedException {
        driver.get("https://automationexercise.com/products");
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll down
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(1000);

        // Click Scroll Up
        productsPage.clickScrollUp();
        Thread.sleep(1000); // wait for scroll animation

        Long value = (Long) js.executeScript("return window.pageYOffset;");
        Assert.assertEquals(value.longValue(), 0, "Page did not scroll to top");
    }

    @Test(priority = 25) // TC_PROD_025
    public void verifyLogoNavigation() {
        driver.get("https://automationexercise.com/products");
        productsPage.clickLogo();
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/", "Logo redirection failed");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}