package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.testng.Assert;
import pages.CheckOutPage;
import utils.DriverFactory;

import java.util.List;

public class CheckOutSteps {

    WebDriver driver = DriverFactory.getDriver();
    CheckOutPage checkoutPage = new CheckOutPage(driver);

    String USER_NAME = "Mohamed Hamada";

    @Given("user is logged out")
    public void user_is_logged_out() {
        driver.get("https://automationexercise.com");
        checkoutPage.logout();
    }

    @Given("user is logged in")
    public void user_is_logged_in() {
        driver.get("https://automationexercise.com");
        checkoutPage.login("mu7ammad23013126@gmail.com", "Entaomry@1125");
    }

    @When("user adds product with index {string} to cart")
    public void user_adds_product_with_index(String index) {
        driver.get("https://automationexercise.com/products");
        checkoutPage.addProductToCart(Integer.parseInt(index));
    }

    @When("user proceeds to checkout")
    public void user_proceeds_to_checkout() {
        checkoutPage.clickProceedToCheckout();
    }

    @Then("register login modal should be displayed")
    public void register_login_modal_should_be_displayed() {
        Assert.assertTrue(checkoutPage.isCheckoutModalDisplayed());
    }

    @Then("user should be navigated to checkout page")
    public void user_should_be_navigated_to_checkout_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout"));
    }

    @Given("user navigates to checkout page")
    @When("user navigates to checkout page directly")
    public void user_navigates_to_checkout_page() {
        driver.get("https://automationexercise.com/checkout");
    }

    @Then("delivery address should contain user name")
    public void delivery_address_should_contain_user_name() {
        Assert.assertTrue(checkoutPage.getDeliveryAddressText().contains(USER_NAME));
    }

    @Then("billing address should contain user name")
    public void billing_address_should_contain_user_name() {
        Assert.assertTrue(checkoutPage.getBillingAddressText().contains(USER_NAME));
    }

    @Given("cart is empty")
    public void cart_is_empty() {
        checkoutPage.clearCart();
    }

    @Then("order table should contain at least {string} items")
    public void order_table_should_contain_at_least_items(String min) {
        Assert.assertTrue(checkoutPage.getOrderRows().size() >= Integer.parseInt(min));
    }

    @When("user updates cart quantity to {string}")
    public void user_updates_cart_quantity_to(String qty) {
        WebElement qtyInput = driver.findElement(By.cssSelector(".cart_quantity_input"));
        qtyInput.clear();
        qtyInput.sendKeys(qty);
        driver.findElement(By.tagName("body")).click();
    }

    @Then("item quantity should be {string}")
    public void item_quantity_should_be(String expectedQty) {
        String qty = driver.findElement(By.cssSelector(".cart_quantity button")).getText();
        Assert.assertEquals(qty, expectedQty);
    }

    @Then("total amount should be greater than {string}")
    public void total_amount_should_be_greater_than(String value) {
        int total = Integer.parseInt(checkoutPage.getTotalAmount().replaceAll("[^0-9]", ""));
        Assert.assertTrue(total > Integer.parseInt(value));
    }

    @Given("user has item in cart")
    public void user_has_item_in_cart() {
        driver.get("https://automationexercise.com/checkout");
        if (checkoutPage.getOrderRows().isEmpty()) {
            driver.get("https://automationexercise.com/products");
            checkoutPage.addProductToCart(0);
            checkoutPage.clickProceedToCheckout();
        }
    }

    @When("user enters comment {string}")
    public void user_enters_comment(String text) {
        checkoutPage.enterComment(text);
    }

    @When("user places the order")
    public void user_places_the_order() {
        checkoutPage.clickPlaceOrder();
    }

    @Then("user should be redirected to payment page")
    public void user_should_be_redirected_to_payment_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/payment"));
    }

    @Then("user should be redirected to login page")
    public void user_should_be_redirected_to_login_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Then("checkout should not load with empty cart")
    public void checkout_should_not_load_with_empty_cart() {
        Assert.assertFalse(driver.getCurrentUrl().contains("/checkout"));
    }

    @Then("incomplete address test is skipped")
    public void incomplete_address_test_is_skipped() {
        System.out.println("Skipping incomplete address TC as demo site does not allow editing.");
    }

    @When("user removes item from cart in new tab")
    public void user_removes_item_from_cart_in_new_tab() {
        String original = driver.getWindowHandle();

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://automationexercise.com/view_cart");
        driver.findElement(By.cssSelector(".cart_quantity_delete")).click();

        driver.close();
        driver.switchTo().window(original);
        driver.navigate().refresh();
    }

    @Then("checkout should be updated to empty cart")
    public void checkout_should_be_updated_to_empty_cart() {
        List<WebElement> rows = driver.findElements(By.cssSelector("#cart_info_table tbody tr"));
        Assert.assertTrue(rows.isEmpty());
    }

    @When("user empties cart in new tab")
    public void user_empties_cart_in_new_tab() {
        String original = driver.getWindowHandle();

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://automationexercise.com/view_cart");
        checkoutPage.clearCart();

        driver.close();
        driver.switchTo().window(original);
    }

    @When("user tries to place order")
    public void user_tries_to_place_order() {
        checkoutPage.clickPlaceOrder();
    }

    @Then("system should not allow order with empty cart")
    public void system_should_not_allow_order_with_empty_cart() {
        Assert.assertFalse(
                driver.getCurrentUrl().contains("payment")
        );
    }

    @When("user resizes window to tablet mode")
    public void user_resizes_window_to_tablet_mode() {
        driver.manage().window().setSize(new Dimension(768, 1024));
    }

    @Then("place order button should be visible in viewport")
    public void place_order_button_should_be_visible_in_viewport() {
        WebElement btn = driver.findElement(By.cssSelector("a[href='/payment']"));
        Assert.assertTrue(btn.getLocation().getX() < 768);
    }
}

