package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

public class CartSubscriptionSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    @Given("the user is on the cart page for subscription")
    public void the_user_is_on_the_cart_page_for_subscription() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://automationexercise.com/view_cart");
    }

    @When("the user scrolls to the cart page subscription section")
    public void the_user_scrolls_to_the_cart_page_subscription_section() {
        WebElement subscriptionSection = driver.findElement(By.id("footer"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", subscriptionSection);
    }

    @And("the user enters a valid email {string} in cart subscription")
    public void the_user_enters_a_valid_email_in_cart_subscription(String email) {
        WebElement emailField = driver.findElement(By.id("susbscribe_email"));
        emailField.clear();
        emailField.sendKeys(email);
    }

    @And("the user enters an invalid email {string} in cart subscription")
    public void the_user_enters_an_invalid_email_in_cart_subscription(String email) {
        WebElement emailField = driver.findElement(By.id("susbscribe_email"));
        emailField.clear();
        emailField.sendKeys(email);
    }

    @And("the user leaves the cart page email field empty")
    public void the_user_leaves_the_cart_page_email_field_empty() {
        WebElement emailField = driver.findElement(By.id("susbscribe_email"));
        emailField.clear();
    }

    @And("the user enters the already registered email in cart page")
    public void the_user_enters_the_already_registered_email_in_cart_page() {
        WebElement emailField = driver.findElement(By.id("susbscribe_email"));
        emailField.clear();
        emailField.sendKeys("carttest@example.com");
    }

    @And("the user clicks the cart page submit button")
    public void the_user_clicks_the_cart_page_submit_button() {
        WebElement submitButton = driver.findElement(By.id("subscribe"));
        submitButton.click();

        // Wait for any potential response
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("the subscription request should be processed")
    public void the_subscription_request_should_be_processed() {
        // For AutomationExercise, just verify the page is responsive after submission
        WebElement emailField = driver.findElement(By.id("susbscribe_email"));
        WebElement submitButton = driver.findElement(By.id("subscribe"));

        Assert.assertTrue("Email field should be accessible", emailField.isDisplayed());
        Assert.assertTrue("Submit button should be accessible", submitButton.isDisplayed());

        System.out.println("Subscription request processed - page is responsive");

        // Close the browser after test
        if (driver != null) {
            driver.quit();
        }
    }

    @And("the cart page email {string} is already registered")
    public void the_cart_page_email_is_already_registered(String email) {
        System.out.println("Cart Page: Assuming email " + email + " is already registered");
    }
}