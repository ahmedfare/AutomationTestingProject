package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.nio.charset.Charset;

public class ContactUsPage {
    private WebDriver driver;

    // Contact Us Form Fields
    private final By nameField = By.cssSelector("input[name=\"name\"]");
    private final By emailField = By.cssSelector("input[data-qa=\"email\"]");
    private final By subjectField = By.cssSelector("input[name=\"subject\"]");
    private final By messageField = By.cssSelector("textarea[name=\"message\"]");
    private final By fileUploadInput = By.cssSelector("input[type=\"file\"]");

    // Form Submission Button
    private final By submitButton = By.cssSelector("input[type=\"submit\"]");

    // Success/Error/Validation Messages
    private final By formStatusMessage = By.cssSelector("div[class=\"status alert alert-success\"]");
    private final By nameErrorMessage = By.cssSelector("div[class=\"status alert alert-success\"]");
    private final By emailErrorMessage = By.cssSelector("div[class=\"status alert alert-success\"]");
    private final By subjectErrorMessage = By.cssSelector("div[class=\"status alert alert-success\"]");
    private final By messageErrorMessage = By.cssSelector("div[class=\"status alert alert-success\"]");
    private final By generalFormError = By.cssSelector("div[class=\"status alert alert-success\"]");

    // Subscription Form Fields
    // ContactUsPage.java
    private By subscriptionStatusMessage = By.cssSelector("input[id=\"susbscribe_email\"]");
    private final By subscriptionEmailField = By.cssSelector("input[id=\"susbscribe_email\"]");
   // private By subscriptionEmailField = By.cssSelector("input[id=\"susbscribe_email\"]");
    private final By subscribeButton = By.cssSelector("i[class=\"fa fa-arrow-circle-o-right\"]");


    // Constructor
    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterSubject(String subject) {
        driver.findElement(subjectField).sendKeys(subject);
    }

    public void enterMessage(String message) {
        driver.findElement(messageField).sendKeys(message);
    }

    public void uploadFile(String filePath) {
        // Selenium requires the absolute path to the file.
        driver.findElement(fileUploadInput).sendKeys(filePath);
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public String getFormStatusMessage() {
        return driver.findElement(formStatusMessage).getText();
    }

    // Subscription Actions/Methods
    public void enterSubscriptionEmail(String email) {
        driver.findElement(subscriptionEmailField).sendKeys(email);
    }

    public void clickSubscribe() {
        driver.findElement(subscribeButton).click();
    }
    public String getSubscriptionStatusMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement statusElement = wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionStatusMessage));
        return statusElement.getText();
    }

    public boolean isSubscriptionEmailFieldRequired() {
        WebElement emailField = driver.findElement(subscriptionEmailField);
        String requiredAttribute = emailField.getAttribute("required");
        return requiredAttribute != null && requiredAttribute.equalsIgnoreCase("true");
    }

}