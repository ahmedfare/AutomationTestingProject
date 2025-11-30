package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class ProductsPage {
    WebDriver driver;
    WebDriverWait wait;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // ================= LOCATORS =================

    // Navigation & Global
    @FindBy(xpath = "//a[@href='/products']") WebElement productsLink;
    @FindBy(css = "img[alt='logo']") WebElement siteLogo;
    @FindBy(id = "scrollUp") WebElement scrollUpBtn;

    // Products Page Elements
    @FindBy(css = ".product-image-wrapper") List<WebElement> allProducts;
    @FindBy(id = "search_product") WebElement searchInput;
    @FindBy(id = "submit_search") WebElement searchBtn;
    @FindBy(css = ".productinfo p") List<WebElement> productTitles;
    @FindBy(css = ".left-sidebar") WebElement leftSidebar;

    // Buttons (Using Lists to handle multiple products)
    @FindBy(xpath = "//a[contains(text(),'View Product')]") List<WebElement> viewProductButtons;
    @FindBy(xpath = "//a[contains(text(),'Add to cart')]") List<WebElement> addToCartButtons;

    // Cart Modal
    @FindBy(id = "cartModal") WebElement cartModal;
    @FindBy(xpath = "//button[contains(text(),'Continue Shopping')]") WebElement continueShoppingBtn;
    @FindBy(xpath = "//u[contains(text(),'View Cart')]") WebElement viewCartLink;
    @FindBy(css = "#cart_info_table tbody tr") List<WebElement> cartRows;

    // Product Details Page
    @FindBy(id = "quantity") WebElement quantityInput;
    // Note: Assuming these buttons exist based on your Test Cases, otherwise we use JS
    @FindBy(css = ".quantity-up") WebElement quantityUpBtn;
    @FindBy(css = ".quantity-down") WebElement quantityDownBtn;
    @FindBy(css = "button.cart") WebElement addToCartDetailsBtn;

    // Reviews
    @FindBy(id = "name") WebElement reviewName;
    @FindBy(id = "email") WebElement reviewEmail;
    @FindBy(id = "review") WebElement reviewComment;
    @FindBy(id = "button-review") WebElement reviewSubmitBtn;
    @FindBy(css = ".alert-success") WebElement successAlert;

    // Subscription
    @FindBy(id = "susbscribe_email") WebElement subscribeEmail;
    @FindBy(id = "subscribe") WebElement subscribeBtn;


    // ================= ACTIONS =================

    public void navigateToProducts() {
        productsLink.click();
    }

    public boolean isProductsPageVisible() {
        return driver.getCurrentUrl().contains("products") && leftSidebar.isDisplayed();
    }

    public void searchProduct(String text) {
        searchInput.clear();
        searchInput.sendKeys(text);
        searchBtn.click();
    }

    public List<String> getProductNames() {
        return productTitles.stream().map(WebElement::getText).toList();
    }

    public int getProductCount() {
        return allProducts.size();
    }

    public void filterByBrand(String brandName) {
        // Dynamic locator for brands
        driver.findElement(By.xpath("//a[contains(text(),'" + brandName + "')]")).click();
    }

    // Index 0 = First Product, Index 1 = Second Product
    public void clickViewProductByIndex(int index) {
        if(index < viewProductButtons.size()) {
            viewProductButtons.get(index).click();
        }
    }

    public void clickAddToCartByIndex(int index) {
        if(index < addToCartButtons.size()) {
            addToCartButtons.get(index).click();
        }
    }

    // Modal Actions
    public boolean isCartModalDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(cartModal)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickContinueShopping() {
        continueShoppingBtn.click();
    }

    public void navigateToCart() {
        viewCartLink.click();
    }

    public int getCartItemsCount() {
        return cartRows.size();
    }

    // Quantity Actions
    public void setQuantity(String qty) {
        quantityInput.clear();
        quantityInput.sendKeys(qty);
    }

    public void incrementQuantity() {
        quantityUpBtn.click();
    }

    public void decrementQuantity() {
        quantityDownBtn.click();
    }

    public String getQuantityValue() {
        return quantityInput.getAttribute("value");
    }

    public void addToCartFromDetails() {
        addToCartDetailsBtn.click();
    }

    // Review Actions
    public void fillReview(String name, String email, String comment) {
        reviewName.sendKeys(name);
        reviewEmail.sendKeys(email);
        reviewComment.sendKeys(comment);
        reviewSubmitBtn.click();
    }

    // Subscription Actions
    public void subscribe(String email) {
        subscribeEmail.sendKeys(email);
        subscribeBtn.click();
    }

    // Footer & Header Actions
    public void clickScrollUp() {
        scrollUpBtn.click();
    }

    public void clickLogo() {
        siteLogo.click();
    }

    // === Helpers for Validation Messages (Negative Testing) ===
    public String getReviewNameValidationMessage() {
        return reviewName.getAttribute("validationMessage");
    }

    public String getReviewEmailValidationMessage() {
        return reviewEmail.getAttribute("validationMessage");
    }

    public String getSubscriptionValidationMessage() {
        return subscribeEmail.getAttribute("validationMessage");
    }

    public String getQuantityValidationMessage() {
        return quantityInput.getAttribute("validationMessage");
    }
}