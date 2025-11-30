package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class UserAuthPage {
	WebDriver driver;
	WebDriverWait wait;

	public UserAuthPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	// ================= LOCATORS =================

	// Header Links
	@FindBy(xpath = "//a[@href='/login']") WebElement signupLoginLink;
	@FindBy(xpath = "//a[@href='/logout']") WebElement logoutLink;
	@FindBy(xpath = "//a[contains(text(), 'Logged in as')]") WebElement loggedInAsText;
	@FindBy(xpath = "//a[contains(text(), 'Delete Account')]") WebElement deleteAccountLink;

	// Login Form
	@FindBy(css = "input[data-qa='login-email']") WebElement loginEmailInput;
	@FindBy(css = "input[data-qa='login-password']") WebElement loginPasswordInput;
	@FindBy(xpath = "//button[@data-qa='login-button']") WebElement loginBtn;
	@FindBy(xpath = "//form[@action='/login']/p") WebElement loginErrorMessage;

	// Signup Form (Initial)
	@FindBy(xpath = "//input[@data-qa='signup-name']") WebElement signupNameInput;
	@FindBy(xpath = "//input[@data-qa='signup-email']") WebElement signupEmailInput;
	@FindBy(xpath = "//button[@data-qa='signup-button']") WebElement signupBtn;
	@FindBy(xpath = "//form[@action='/signup']/p") WebElement signupErrorMessage;

	// Signup Form (Details)
	@FindBy(id = "id_gender1") WebElement titleMr;
	@FindBy(id = "password") WebElement signupPasswordInput;
	@FindBy(id = "days") WebElement dayDropdown;
	@FindBy(id = "months") WebElement monthDropdown;
	@FindBy(id = "years") WebElement yearDropdown;
	@FindBy(id = "first_name") WebElement firstNameInput;
	@FindBy(id = "last_name") WebElement lastNameInput;
	@FindBy(id = "address1") WebElement addressInput;
	@FindBy(id = "country") WebElement countryDropdown;
	@FindBy(id = "state") WebElement stateInput;
	@FindBy(id = "city") WebElement cityInput;
	@FindBy(id = "zipcode") WebElement zipcodeInput;
	@FindBy(id = "mobile_number") WebElement mobileInput;
	@FindBy(xpath = "//button[@data-qa='create-account']") WebElement createAccountBtn;

	// Account Created/Deleted
	@FindBy(xpath = "//b[contains(text(), 'Account Created!')]") WebElement accountCreatedMsg;
	@FindBy(xpath = "//a[@data-qa='continue-button']") WebElement continueBtn;

	// ================= ACTIONS =================

	public void navigateToLogin() {
		signupLoginLink.click();
	}

	// --- Login Actions ---
	public void login(String email, String password) {
		loginEmailInput.clear();
		loginEmailInput.sendKeys(email);
		loginPasswordInput.clear();
		loginPasswordInput.sendKeys(password);
		loginBtn.click();
	}

	public void clickLogout() {
		logoutLink.click();
	}

	public boolean isLoggedIn() {
		try {
			return loggedInAsText.isDisplayed();
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public boolean isLogoutVisible() {
		try {
			return logoutLink.isDisplayed();
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public String getLoginErrorText() {
		return wait.until(ExpectedConditions.visibilityOf(loginErrorMessage)).getText();
	}

	// --- Signup Actions ---
	public void initialSignup(String name, String email) {
		signupNameInput.sendKeys(name);
		signupEmailInput.sendKeys(email);
		signupBtn.click();
	}

	public void fillAccountDetails(String password, String fName, String lName, String address, String state, String city, String zip, String mobile) {
		if(titleMr.isEnabled()) titleMr.click();
		signupPasswordInput.sendKeys(password);

		new Select(dayDropdown).selectByValue("6");
		new Select(monthDropdown).selectByVisibleText("July");
		new Select(yearDropdown).selectByValue("2003");

		firstNameInput.sendKeys(fName);
		lastNameInput.sendKeys(lName);
		addressInput.sendKeys(address);
		new Select(countryDropdown).selectByVisibleText("United States");
		stateInput.sendKeys(state);
		cityInput.sendKeys(city);
		zipcodeInput.sendKeys(zip);
		mobileInput.sendKeys(mobile);

		// Scroll to button
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createAccountBtn);
		createAccountBtn.click();
	}

	public boolean isAccountCreatedMsgVisible() {
		try {
			return accountCreatedMsg.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public String getSignupErrorText() {
		return wait.until(ExpectedConditions.visibilityOf(signupErrorMessage)).getText();
	}

	// --- Validation Message Helpers (HTML5) ---
	public String getLoginEmailValidationMessage() {
		return loginEmailInput.getAttribute("validationMessage");
	}

	public String getLoginPasswordValidationMessage() {
		return loginPasswordInput.getAttribute("validationMessage");
	}

	public String getSignupEmailValidationMessage() {
		return signupEmailInput.getAttribute("validationMessage");
	}

	public String getSignupNameValidationMessage() {
		return signupNameInput.getAttribute("validationMessage");
	}

	// --- Password Visibility Helpers ---
	public String getPasswordInputType() {
		return loginPasswordInput.getAttribute("type");
	}

	// Note: AutomationExercise might not implement "Show Password" eye icon natively,
	// assuming logic based on typical behavior if locator provided.
}
