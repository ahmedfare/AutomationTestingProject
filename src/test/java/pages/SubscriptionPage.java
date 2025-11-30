package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverFactory;

import java.time.Duration;
import java.util.List;

public class SubscriptionPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    // Home page subscription locators for Automation Exercise
    private By subscriptionSection = By.xpath("//h2[contains(text(), 'Subscription')]");
    private By homeSubscriptionEmail = By.id("susbscribe_email");
    private By homeSubmitButton = By.id("subscribe");
    private By alertMessages = By.cssSelector(".alert.alert-success, .alert.alert-danger");
    private By footerSection = By.id("footer");

    public SubscriptionPage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
    }

    public void navigateToHomepage() {
        driver.get("https://automationexercise.com/");
        waitForPageToLoad();
    }

    public void scrollToHomeSubscription() {
        try {
            // Scroll to footer where subscription is located
            WebElement footer = driver.findElement(footerSection);
            js.executeScript("arguments[0].scrollIntoView(true);", footer);
            Thread.sleep(1000);

            // Wait for subscription section to be visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionSection));
            System.out.println("Scrolled to home subscription section");
        } catch (Exception e) {
            System.out.println("Error scrolling to subscription: " + e.getMessage());
        }
    }

    public boolean isSubscriptionSectionVisible() {
        try {
            WebElement section = wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionSection));
            return section.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void enterHomeEmail(String email) {
        try {
            WebElement emailField = wait.until(ExpectedConditions.elementToBeClickable(homeSubscriptionEmail));
            emailField.clear();
            emailField.sendKeys(email);
            System.out.println("Entered email: " + email);
        } catch (Exception e) {
            throw new RuntimeException("Could not enter email: " + e.getMessage());
        }
    }

    public void clearHomeEmail() {
        try {
            WebElement emailField = wait.until(ExpectedConditions.elementToBeClickable(homeSubscriptionEmail));
            emailField.clear();
            System.out.println("Cleared email field");
        } catch (Exception e) {
            throw new RuntimeException("Could not clear email field: " + e.getMessage());
        }
    }

    public void clickHomeSubmit() {
        try {
            WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(homeSubmitButton));
            submitBtn.click();
            System.out.println("Clicked home submit button");
            Thread.sleep(3000); // Wait longer for response
        } catch (Exception e) {
            throw new RuntimeException("Could not click submit button: " + e.getMessage());
        }
    }

    public String getAlertMessage() {
        try {
            // Wait for any alert message to appear
            WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(alertMessages));
            String message = alert.getText().trim();
            System.out.println("Alert message found: " + message);
            return message;
        } catch (Exception e) {
            System.out.println("No alert message found");
            return "";
        }
    }

    public boolean isSuccessMessageVisible() {
        String message = getAlertMessage();
        return !message.isEmpty() && message.toLowerCase().contains("success");
    }

    public boolean isErrorMessageVisible() {
        String message = getAlertMessage();
        return !message.isEmpty() && (
                message.toLowerCase().contains("error") ||
                        message.toLowerCase().contains("invalid") ||
                        message.toLowerCase().contains("already exist")
        );
    }

    public boolean isAlreadyRegisteredErrorVisible() {
        String message = getAlertMessage();
        return !message.isEmpty() && message.toLowerCase().contains("already exist");
    }

    public boolean isSubmissionBlocked() {
        try {
            // Check if email field has HTML5 validation
            WebElement emailField = driver.findElement(homeSubscriptionEmail);
            String validationMessage = emailField.getAttribute("validationMessage");
            boolean hasHTML5Validation = validationMessage != null && !validationMessage.isEmpty();

            // Check if submit button is disabled
            WebElement submitBtn = driver.findElement(homeSubmitButton);
            boolean isButtonDisabled = !submitBtn.isEnabled();

            return hasHTML5Validation || isButtonDisabled;
        } catch (Exception e) {
            return false;
        }
    }

    // Debug method to check what's actually on the page
    public void debugPageElements() {
        System.out.println("=== DEBUG PAGE ELEMENTS ===");

        // Check subscription section
        try {
            WebElement section = driver.findElement(subscriptionSection);
            System.out.println("Subscription section found: " + section.getText());
        } catch (Exception e) {
            System.out.println("Subscription section NOT found");
        }

        // Check email field
        try {
            WebElement emailField = driver.findElement(homeSubscriptionEmail);
            System.out.println("Email field found. Value: " + emailField.getAttribute("value"));
        } catch (Exception e) {
            System.out.println("Email field NOT found");
        }

        // Check submit button
        try {
            WebElement submitBtn = driver.findElement(homeSubmitButton);
            System.out.println("Submit button found. Enabled: " + submitBtn.isEnabled());
        } catch (Exception e) {
            System.out.println("Submit button NOT found");
        }

        // Check for any alert messages
        List<WebElement> alerts = driver.findElements(alertMessages);
        System.out.println("Number of alert elements found: " + alerts.size());
        for (WebElement alert : alerts) {
            System.out.println("Alert text: " + alert.getText());
        }

        System.out.println("===========================");
    }

    private void waitForPageToLoad() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}