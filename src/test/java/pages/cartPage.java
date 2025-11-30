package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class cartPage {

    WebDriver driver;

    public cartPage(WebDriver driver) {
        this.driver = driver;
    }

    // ====== CSS LOCATORS ======

    private By productRow(int id) {
        return By.cssSelector("#product-" + id);
    }

    private By quantityBtn(int id) {
        return By.cssSelector("#product-" + id + " button.cart_quantity");
    }

    private By deleteBtn(int id) {
        return By.cssSelector("#product-" + id + " a.cart_quantity_delete");
    }

    private By unitPrice(int id) {
        return By.cssSelector("#product-" + id + " td.cart_price > p");
    }

    private By subtotalPrice(int id) {
        return By.cssSelector("#product-" + id + " p.cart_total_price");
    }

    private By emptyCartMsg = By.cssSelector("#empty_cart");

    private By checkoutBtn = By.cssSelector(".check_out");

    private By continueShopping = By.cssSelector("a[href='/products']");

    public By productImage(int id) {
        return By.cssSelector("#product-" + id + " td.cart_product a");
    }

    public By productName(int id) {
        return By.cssSelector("#product-" + id + " td.cart_description a");
    }

    public By productImageTag(int id) {
        return By.cssSelector("#product-" + id + " td.cart_product img");
    }
    @FindBy(xpath = "//h2[text()='Subscription']")
    private WebElement subscriptionHeader;

    @FindBy(id = "susbscribe_email")
    private WebElement subscribeEmailInput;

    @FindBy(id = "subscribe")
    private WebElement subscribeButton;

    @FindBy(css = ".alert-success")
    private WebElement successAlert;

    @FindBy(css = ".alert-danger")
    private WebElement errorAlert;


    // ===== ACTIONS =====

    public boolean isProductDisplayed(int id) {
        return driver.findElement(productRow(id)).isDisplayed();
    }

    public String getQuantity(int id) {
        return driver.findElement(quantityBtn(id)).getText();
    }

    public void deleteProduct(int id) {
        driver.findElement(deleteBtn(id)).click();
    }

    public String getUnitPrice(int id) {
        return driver.findElement(unitPrice(id)).getText();
    }

    public String getSubtotal(int id) {
        return driver.findElement(subtotalPrice(id)).getText();
    }

    public boolean isEmptyMessageVisible() {
        return driver.findElement(emptyCartMsg).isDisplayed();
    }

    public void clickCheckout() {
        driver.findElement(checkoutBtn).click();
    }

    public void clickContinueShopping() {
        driver.findElement(continueShopping).click();
    }

    public void clickProductImage(int id) {
        driver.findElement(productImage(id)).click();
    }

    public String getProductName(int id) {
        return driver.findElement(productName(id)).getText();
    }

    public String getProductImageSrc(int id) {
        return driver.findElement(productImageTag(id)).getAttribute("src");
    }
    public void navigateToCartPage() {
        driver.get("https://automationexercise.com/view_cart");
    }

    public void scrollToSubscription() {
        utils.BrowserUtils.scrollToElement(subscriptionHeader);
    }

    public void enterSubscriptionEmail(String email) {
        subscribeEmailInput.clear();
        subscribeEmailInput.sendKeys(email);
    }

    public void clickSubscribeButton() {
        subscribeButton.click();
    }

    public boolean isSuccessMessageVisible() {
        return successAlert.isDisplayed() &&
                successAlert.getText().contains("You have been successfully subscribed!");
    }

    public boolean isErrorMessageVisible() {
        return errorAlert.isDisplayed();
    }

    public String getErrorMessage() {
        return errorAlert.getText();
    }
}

