package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CheckOutPage {
    WebDriver driver;
    WebDriverWait wait;

    public CheckOutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // ================= LOCATORS =================

    // Login Elements
    @FindBy(css = "a[href='/login']") WebElement loginLink;
    @FindBy(css = "a[href='/logout']") WebElement logoutLink;
    @FindBy(css = "input[data-qa='login-email']") WebElement emailInput;
    @FindBy(css = "input[data-qa='login-password']") WebElement passwordInput;
    @FindBy(css = "button[data-qa='login-button']") WebElement loginBtn;
    @FindBy(xpath = "//li//a[contains(text(), 'Logged in as')]") WebElement loggedInAsUser;

    // Cart & Checkout Elements
    @FindBy(css = ".btn.check_out") WebElement proceedToCheckoutBtn;
    @FindBy(id = "checkout-modal") WebElement checkoutModal;
    @FindBy(xpath = "//div[@id='checkout-modal']//a[@href='/login']") WebElement modalLoginLink;
    @FindBy(xpath = "//u[contains(text(),'Register / Login')]") WebElement modalRegisterLoginLink;

    // Address Details
    @FindBy(id = "address_delivery") WebElement deliveryAddressBox;
    @FindBy(id = "address_invoice") WebElement billingAddressBox;

    // Order Table
    @FindBy(id = "cart_info_table") WebElement orderTable;
    @FindBy(xpath = "//tbody/tr") List<WebElement> orderRows;
    @FindBy(id = "total_amount") WebElement totalAmountLabel;

    // Comment & Place Order
    @FindBy(name = "message") WebElement commentTextArea;
    @FindBy(css = "a[href='/payment']") WebElement placeOrderBtn;

    // Product Actions (Helpers)
    @FindBy(css = ".add-to-cart") List<WebElement> addToCartButtons;
    @FindBy(xpath = "//u[contains(text(),'View Cart')]") WebElement viewCartModalLink;
    @FindBy(css = ".cart_quantity_delete") WebElement deleteItemBtn;
    @FindBy(css = "a[href='/view_cart']") WebElement headerViewCartLink;

    public CheckOutPage() {

    }


    // ================= ACTIONS =================

    // --- Login / Logout Helpers ---
    public void login(String email, String password) {
        try {
            if (logoutLink.isDisplayed()) return; // Already logged in
        } catch (Exception e) {
            // Not logged in, proceed
        }

        loginLink.click();
        emailInput.sendKeys(email);
        passwordInput.sendKeys(password);
        loginBtn.click();
    }

    public void logout() {
        try {
            logoutLink.click();
        } catch (Exception e) {
            // Already logged out
        }
    }

    public boolean isLoggedIn() {
        try {
            return logoutLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // --- Cart Actions ---
    public void addProductToCart(int index) {
        // Scroll to product first
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCartButtons.get(index));

        // Click using JS to avoid ads overlay
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartButtons.get(index));

        // Wait for modal and click View Cart
        wait.until(ExpectedConditions.visibilityOf(viewCartModalLink)).click();
    }

    public void clearCart() {
        headerViewCartLink.click();
        List<WebElement> deleteBtns = driver.findElements(By.cssSelector(".cart_quantity_delete"));
        for (WebElement btn : deleteBtns) {
            btn.click();
            try { Thread.sleep(500); } catch (Exception e){} // Stability wait
        }
    }

    // --- Checkout Actions ---
    public void clickProceedToCheckout() {
        proceedToCheckoutBtn.click();
    }

    public boolean isCheckoutModalDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(checkoutModal)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getDeliveryAddressText() {
        return deliveryAddressBox.getText();
    }

    public String getBillingAddressText() {
        return billingAddressBox.getText();
    }

    public List<WebElement> getOrderRows() {
        return orderRows;
    }

    public String getTotalAmount() {
        return totalAmountLabel.getText(); // e.g., "Rs. 500"
    }

    public void enterComment(String comment) {
        commentTextArea.sendKeys(comment);
    }

    public void clickPlaceOrder() {
        // JS Click to avoid ads near the button
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", placeOrderBtn);
    }
}
