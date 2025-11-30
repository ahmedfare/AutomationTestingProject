package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import pages.cartPage;
import utils.BrowserUtils;

import java.time.Duration;

import org.testng.Assert;

public class cartSteps {

    WebDriver driver;
    WebDriverWait wait;
    cartPage cart;
    String beforeUrl;

    public void start() {
        if (driver == null) {
            driver = new ChromeDriver();
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            cart = new cartPage(driver);
            driver.manage().window().maximize();
        }
    }

    @Given("I open the home page")
    public void openHome() {
        start();
        driver.get("https://automationexercise.com/");
    }

    @Given("I open the cart page")
    public void openCartPage() {
        BrowserUtils.safeClick(driver, wait, By.cssSelector("a[href='/view_cart']"));
    }

    @Given("I open the cart page directly")
    public void openCartDirect() {
        start();
        driver.get("https://automationexercise.com/view_cart");
    }

    @When("I add product {int} to cart")
    public void addProduct(Integer id) {
        BrowserUtils.safeClick(driver, wait, By.cssSelector("a[href='/products']"));
        BrowserUtils.safeClick(driver, wait, By.cssSelector("a[href='/product_details/" + id + "']"));
        BrowserUtils.safeClick(driver, wait, By.cssSelector("button.cart"));
    }

    @When("I add product {int} to cart and continue shopping")
    public void addProductContinue(Integer id) {
        addProduct(id);
        BrowserUtils.safeClick(driver, wait, By.cssSelector("button.close-modal"));
    }

    @Then("Product {int} should be displayed in cart")
    public void productDisplayed(Integer id) {
        Assert.assertTrue(cart.isProductDisplayed(id));
    }

    @Then("Quantity of product {int} should be {string}")
    public void checkQuantity(Integer id, String qty) {
        Assert.assertEquals(cart.getQuantity(id), qty);
    }

    @When("I delete product {int} from cart")
    public void deleteProduct(Integer id) {
        cart.deleteProduct(id);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("#product-" + id)));
    }

    @Then("Product {int} should not be visible")
    public void productNotVisible(Integer id) {
        Assert.assertTrue(driver.findElements(By.cssSelector("#product-" + id)).isEmpty());
    }

    @Then("The empty cart message should appear")
    public void emptyMessage() {
        Assert.assertTrue(cart.isEmptyMessageVisible());
    }

    @Then("Quantity element for product {int} should not be editable")
    public void qtyNotEditable(Integer id) {
        String tag = driver.findElement(By.cssSelector("#product-" + id + " button.cart_quantity")).getTagName();
        Assert.assertEquals(tag, "button");
    }

    @Then("Unit price of product {int} should be {string}")
    public void unitPrice(Integer id, String price) {
        Assert.assertEquals(cart.getUnitPrice(id), price);
    }

    @Then("Subtotal for product {int} should be {string}")
    public void subtotal(Integer id, String total) {
        Assert.assertEquals(cart.getSubtotal(id), total);
    }

    @Then("Grand total should be {string}")
    public void grandTotal(String total) {
        String value = driver.findElement(By.cssSelector("span:contains('Total Amount') + span")).getText();
        Assert.assertEquals(value, total);
    }

    @Then("Product {int} name should be {string}")
    public void checkName(Integer id, String expected) {
        Assert.assertEquals(cart.getProductName(id), expected);
    }

    @Then("Product {int} image should be correct")
    public void checkImage(Integer id) {
        Assert.assertTrue(cart.getProductImageSrc(id).contains("/get_product_picture/" + id));
    }

    @When("I click the image of product {int}")
    public void clickImage(Integer id) {
        beforeUrl = driver.getCurrentUrl();
        cart.clickProductImage(id);
    }

    @Then("URL should not change")
    public void urlSame() throws Exception {
        Thread.sleep(1000);
        Assert.assertEquals(driver.getCurrentUrl(), beforeUrl);
    }

    @When("I click Continue Shopping")
    public void continueShopping() {
        cart.clickContinueShopping();
    }

    @Then("I should be redirected to products page")
    public void productsPage() {
        wait.until(ExpectedConditions.urlContains("/products"));
    }

    @Then("Quantities for products 5 and 6 should not change after refresh")
    public void qtyRefresh() {
        String q5 = cart.getQuantity(5);
        String q6 = cart.getQuantity(6);

        driver.navigate().refresh();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#product-5")));

        Assert.assertEquals(cart.getQuantity(5), q5);
        Assert.assertEquals(cart.getQuantity(6), q6);
    }

    @When("I logout and login again")
    public void logoutLogin() {
        BrowserUtils.safeClick(driver, wait, By.cssSelector("a[href='/logout']"));
        BrowserUtils.safeClick(driver, wait, By.cssSelector("a[href='/login']"));
        BrowserUtils.safeClick(driver, wait, By.cssSelector("a[href='/view_cart']"));
    }

    @When("I click checkout")
    public void clickCheckout() {
        cart.clickCheckout();
    }

    @Then("I should be redirected to checkout page")
    public void checkoutPage() {
        wait.until(ExpectedConditions.urlContains("/checkout"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout"));
    }

    @Then("The login modal should appear")
    public void checkoutModal() {
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#checkoutModal")));
        Assert.assertTrue(modal.getText().contains("Register / Login"));
    }
}
