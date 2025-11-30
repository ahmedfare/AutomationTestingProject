package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverFactory;

import java.time.Duration;

public class CartSubscriptionPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CartSubscriptionPage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Locators for AutomationExercise website
    @FindBy(id = "susbscribe_email")
    private WebElement subscriptionEmailInput;

    @FindBy(id = "subscribe")
    private WebElement subscriptionSubmitButton;

    // Success message locator (this works based on test 1 passing)
    @FindBy(css = ".alert-success")
    private WebElement successMessage;

    @FindBy(xpath = "//div[contains(@class, 'alert-success')]")
    private WebElement successMessageXpath;

    @FindBy(xpath = "//div[contains(text(), 'successfully subscribed') or contains(text(), 'You have been successfully')]")
    private WebElement successMessageText;

    // Error message locators (these don't exist on this site)
    @FindBy(css = ".alert-danger")
    private WebElement errorMessage;

    @FindBy(id = "footer")
    private WebElement subscriptionSection;

    // Store subscription state
    private boolean subscriptionAttempted = false;

    // Navigation methods
    public void navigateToCartPage() {
        driver.get("https://automationexercise.com/view_cart");
        waitForPageToLoad();
    }

    public void scrollToSubscriptionSection() {
        try {
            scrollToElement(subscriptionSection);
        } catch (Exception e) {
            scrollToBottom();
        }
    }

    // Interaction methods
    public void enterSubscriptionEmail(String email) {
        waitForElementToBeVisible(subscriptionEmailInput);
        subscriptionEmailInput.clear();
        subscriptionEmailInput.sendKeys(email);
    }

    public void clickSubscriptionSubmit() {
        waitForElementToBeClickable(subscriptionSubmitButton);
        subscriptionSubmitButton.click();
        subscriptionAttempted = true;

        // Wait for any potential response
        try {
            Thread.sleep(2000); // Wait 2 seconds for any UI update
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void leaveEmailFieldEmpty() {
        waitForElementToBeVisible(subscriptionEmailInput);
        subscriptionEmailInput.clear();
    }

    // Validation methods - UPDATED for actual website behavior
    public String getSuccessMessage() {
        try {
            // Try multiple success message locators
            if (waitForElementToBeVisible(successMessage, 3)) {
                return successMessage.getText();
            } else if (waitForElementToBeVisible(successMessageXpath, 3)) {
                return successMessageXpath.getText();
            } else if (waitForElementToBeVisible(successMessageText, 3)) {
                return successMessageText.getText();
            }
        } catch (Exception e) {
            // Success message not found
        }
        return "";
    }

    public String getErrorMessage() {
        // This website doesn't show error messages for subscription
        // Always returns empty string
        return "";
    }

    // NEW: Check if subscription was successful
    public boolean isSubscriptionSuccessful() {
        return !getSuccessMessage().isEmpty();
    }

    // NEW: Check if subscription was attempted but failed
    public boolean isSubscriptionFailed() {
        return subscriptionAttempted && getSuccessMessage().isEmpty();
    }

    // NEW: Get current email value from input field
    public String getCurrentEmailValue() {
        try {
            return subscriptionEmailInput.getAttribute("value");
        } catch (Exception e) {
            return "";
        }
    }

    // NEW: Check if email field is empty
    public boolean isEmailFieldEmpty() {
        String value = getCurrentEmailValue();
        return value == null || value.trim().isEmpty();
    }

    public boolean isSubmitButtonEnabled() {
        try {
            return subscriptionSubmitButton.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSuccessMessageDisplayed() {
        return isSubscriptionSuccessful();
    }

    public boolean isErrorMessageDisplayed() {
        return false; // This site never shows error messages
    }

    // Helper methods
    private boolean waitForElementToBeVisible(WebElement element, int timeoutSeconds) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            shortWait.until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void waitForElementToBeVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    private void waitForElementToBeClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    private void scrollToElement(WebElement element) {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", element);
    }

    private void scrollToBottom() {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    private void waitForPageToLoad() {
        wait.until(webDriver ->
                ((org.openqa.selenium.JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState").equals("complete"));
    }

    // Debug method
    public void debugPageElements() {
        System.out.println("=== DEBUG PAGE ELEMENTS ===");
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());

        try {
            System.out.println("Email input displayed: " + subscriptionEmailInput.isDisplayed());
            System.out.println("Email input value: '" + getCurrentEmailValue() + "'");
            System.out.println("Email input type: " + subscriptionEmailInput.getAttribute("type"));
            System.out.println("Email input required: " + subscriptionEmailInput.getAttribute("required"));
            System.out.println("Email field empty: " + isEmailFieldEmpty());
        } catch (Exception e) {
            System.out.println("Email input NOT found");
        }

        try {
            System.out.println("Submit button displayed: " + subscriptionSubmitButton.isDisplayed());
            System.out.println("Submit button enabled: " + subscriptionSubmitButton.isEnabled());
        } catch (Exception e) {
            System.out.println("Submit button NOT found");
        }

        System.out.println("Success message displayed: " + isSuccessMessageDisplayed());
        System.out.println("Success message text: '" + getSuccessMessage() + "'");
        System.out.println("Subscription attempted: " + subscriptionAttempted);
        System.out.println("Subscription successful: " + isSubscriptionSuccessful());
        System.out.println("Subscription failed: " + isSubscriptionFailed());
    }
}