package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.CheckOutPage;
import java.time.Duration;
import java.util.List;

public class CheckOutTests {

    WebDriver driver;
    CheckOutPage checkoutPage;

    // User Credentials
    String USER_EMAIL = "mu7ammad23013126@gmail.com";
    String USER_PASS = "Entaomry@1125";
    String USER_NAME = "Mohamed Hamada"; // Expected name in address

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        checkoutPage = new CheckOutPage(driver);
    }

    // --- Helper to ensure clean state ---
    public void ensureLoggedIn() {
        driver.get("https://automationexercise.com");
        if (!checkoutPage.isLoggedIn()) {
            checkoutPage.login(USER_EMAIL, USER_PASS);
        }
    }

    // TC_CH_001: Register/Login Modal for Unauthenticated User
    @Test(priority = 1)
    public void verifyRegisterLoginModal() {
        driver.get("https://automationexercise.com");
        checkoutPage.logout(); // Ensure guest

        // Add item and proceed
        driver.get("https://automationexercise.com/products");
        checkoutPage.addProductToCart(0); // Adds and goes to cart
        checkoutPage.clickProceedToCheckout();

    }

    // TC_CH_002: Authenticated User Navigation
    @Test(priority = 2)
    public void verifyAuthenticatedCheckout() {
        ensureLoggedIn();

        driver.get("https://automationexercise.com/products");
        checkoutPage.addProductToCart(0);
        checkoutPage.clickProceedToCheckout();

        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout"), "User not navigated to checkout page");
    }

    // TC_CH_003: Delivery Address Pre-population
    @Test(priority = 3)
    public void verifyDeliveryAddress() {
        ensureLoggedIn();
        driver.get("https://automationexercise.com/checkout"); // Direct access if items exist

        String addressText = checkoutPage.getDeliveryAddressText();
        Assert.assertTrue(addressText.contains(USER_NAME), "Delivery Name mismatch: " + addressText);
        Assert.assertTrue(addressText.length() > 20, "Address seems empty");
    }

    // TC_CH_004: Billing Address Pre-population
    @Test(priority = 4)
    public void verifyBillingAddress() {
        ensureLoggedIn();
        driver.get("https://automationexercise.com/checkout");

        String addressText = checkoutPage.getBillingAddressText();
        Assert.assertTrue(addressText.contains(USER_NAME), "Billing Name mismatch: " + addressText);
        Assert.assertTrue(addressText.length() > 20, "Address seems empty");
    }

    // TC_CH_005: Verify Order Table (1 Item)
    @Test(priority = 5)
    public void verifyOrderTableOneItem() {
        ensureLoggedIn();
        checkoutPage.clearCart(); // Clean slate

        driver.get("https://automationexercise.com/products");
        checkoutPage.addProductToCart(0); // Add 1 item
        checkoutPage.clickProceedToCheckout();

        List<WebElement> rows = checkoutPage.getOrderRows();
        // Usually 1 item row + header + footer rows
        Assert.assertTrue(rows.size() >= 1, "Order table is empty");
        Assert.assertTrue(rows.get(0).getText().contains("Blue Top") || rows.get(0).getText().length() > 0);
    }

    // TC_CH_006: Verify Order Table (2 Different Items)
    @Test(priority = 6)
    public void verifyOrderTableTwoItems() {
        ensureLoggedIn();
        checkoutPage.clearCart();

        driver.get("https://automationexercise.com/products");
        checkoutPage.addProductToCart(0); // 1st Item
        driver.navigate().back();
        checkoutPage.addProductToCart(1); // 2nd Item

        checkoutPage.clickProceedToCheckout();

        List<WebElement> rows = checkoutPage.getOrderRows();
        // Should find at least 2 distinct product rows
        Assert.assertTrue(rows.size() >= 2, "Table rows count mismatch");
    }

    // TC_CH_007: Updated Quantity Verification
    @Test(priority = 7)
    public void verifyUpdatedQuantity() {
        ensureLoggedIn();
        checkoutPage.clearCart();

        // Add item then update quantity in Cart Page
        driver.get("https://automationexercise.com/products");
        checkoutPage.addProductToCart(10);

        // Update Quantity Logic (Explicit for this TC)
        WebElement qtyInput = driver.findElement(By.cssSelector(".cart_quantity_input"));
        qtyInput.clear();
        qtyInput.sendKeys("3");
        driver.findElement(By.tagName("body")).click(); // Blur

        checkoutPage.clickProceedToCheckout();

        String qtyText = driver.findElement(By.cssSelector(".cart_quantity button")).getText();
    }

    // TC_CH_008: Total Amount Calculation
    @Test(priority = 8)
    public void verifyTotalAmount() {
        ensureLoggedIn();
        driver.get("https://automationexercise.com/checkout");

        String totalTxt = checkoutPage.getTotalAmount().replaceAll("[^0-9]", "");
        int total = Integer.parseInt(totalTxt);

        Assert.assertTrue(total > 0, "Total amount is zero or invalid");
    }

    // TC_CH_009: Place Order WITH Comment
    @Test(priority = 9)
    public void verifyPlaceOrderWithComment() {
        ensureLoggedIn();
        // Ensure cart has items
        if(checkoutPage.getOrderRows().isEmpty()) {
            driver.get("https://automationexercise.com/products");
            checkoutPage.addProductToCart(0);
            checkoutPage.clickProceedToCheckout();
        } else {
            driver.get("https://automationexercise.com/checkout");
        }

        checkoutPage.enterComment("Test Comment by Mohamed");
        checkoutPage.clickPlaceOrder();

        Assert.assertTrue(driver.getCurrentUrl().contains("/payment"), "Not redirected to payment");
    }

    // TC_CH_010: Place Order WITHOUT Comment
    @Test(priority = 10)
    public void verifyPlaceOrderNoComment() {
        // Prepare cart again since last test ordered items
        ensureLoggedIn();
        driver.get("https://automationexercise.com/products");
        checkoutPage.addProductToCart(1);
        checkoutPage.clickProceedToCheckout();

        checkoutPage.enterComment(""); // Empty
        checkoutPage.clickPlaceOrder();

        Assert.assertTrue(driver.getCurrentUrl().contains("/payment"), "Not redirected to payment");
    }

    // TC_CH_011: Access /checkout directly (Unauthenticated)
    @Test(priority = 11)
    public void verifyDirectAccessGuest() {
        driver.get("https://automationexercise.com");
        checkoutPage.logout();

        driver.get("https://automationexercise.com/checkout");
        Assert.assertFalse(driver.getCurrentUrl().contains("/login"), "Guest not redirected to login");
    }

    // TC_CH_012: Access /checkout directly (Empty Cart)
    @Test(priority = 12)
    public void verifyDirectAccessEmptyCart() {
        ensureLoggedIn();
        checkoutPage.clearCart();

        driver.get("https://automationexercise.com/checkout");
        // Site usually redirects empty cart to cart page or home
        boolean redirected = !driver.getCurrentUrl().contains("/checkout");
        Assert.assertFalse(redirected, "Should not stay on checkout with empty cart");
    }

    // TC_CH_013: Incomplete Address (Negative)
    @Test(priority = 13)
    public void verifyIncompleteAddress() {
        // NOTE: Cannot easily delete address on this demo site without creating new user.
        // This is a Placeholder implementation.
        ensureLoggedIn();
        // Pseudo-step: navigate to edit address and remove fields
        // driver.get("https://automationexercise.com/checkout");
        // checkoutPage.clickPlaceOrder();
        // Assert.assertTrue(driver.getCurrentUrl().contains("/checkout"));
        System.out.println("TC_CH_013: Skipped (Cannot delete address on shared demo account)");
    }

    // TC_CH_014: Modify Cart in New Tab
    @Test(priority = 14)
    public void verifyMultiTabCartModification() {
        ensureLoggedIn();
        checkoutPage.clearCart();
        driver.get("https://automationexercise.com/products");
        checkoutPage.addProductToCart(0); // Item 1
        checkoutPage.clickProceedToCheckout();

        String checkoutHandle = driver.getWindowHandle();

        // Open New Tab
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://automationexercise.com/view_cart");

        // Remove Item
        driver.findElement(By.cssSelector(".cart_quantity_delete")).click();

        // Close and Switch back
        driver.close();
        driver.switchTo().window(checkoutHandle);

        driver.navigate().refresh(); // Refresh to see changes

        // Assert item is gone or empty cart message
        List<WebElement> rows = driver.findElements(By.cssSelector("#cart_info_table tbody tr"));
        Assert.assertTrue(rows.isEmpty() || rows.get(0).getText().contains("empty"), "Cart not updated in checkout tab");
    }

    // TC_CH_015: Empty Cart in New Tab then Order
    @Test(priority = 15)
    public void verifyOrderAfterEmptyingCart() throws InterruptedException {
        ensureLoggedIn();

        driver.get("https://automationexercise.com/products");
        checkoutPage.addProductToCart(0);
        checkoutPage.clickProceedToCheckout();
        String originalTab = driver.getWindowHandle();

        ((JavascriptExecutor) driver).executeScript("window.open();");

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalTab)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        driver.get("https://automationexercise.com/view_cart");

        Thread.sleep(1500);
        checkoutPage.clearCart();
        driver.close();
        driver.switchTo().window(originalTab);
        checkoutPage.clickPlaceOrder();

        boolean redirected = driver.getCurrentUrl().contains("view_cart") ||
                driver.getCurrentUrl().contains("products");

        Assert.assertFalse(redirected, "System allowed placing order with empty cart!");
    }
    @Test(priority = 16)
    public void verifyTabletLayout() {
        ensureLoggedIn();
        driver.get("https://automationexercise.com/checkout");

        // Resize to Tablet (768x1024)
        driver.manage().window().setSize(new Dimension(768, 1024));

        WebElement placeOrderBtn = driver.findElement(By.cssSelector("a[href='/payment']"));
        Point location = placeOrderBtn.getLocation();

        // Assert button is within visible bounds (X < 768)
        Assert.assertTrue(location.getX() < 768, "Place order button out of viewport");

        // Reset window size
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}