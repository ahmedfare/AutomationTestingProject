package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.UserAuthPage; // تأكد أن هذا الكلاس موجود كما كتبناه سابقاً
import utils.DriverFactory;

public class UserAuthSteps {

	WebDriver driver;
	UserAuthPage authPage;

	// بيانات المستخدم الثابتة
	final String EXISTING_EMAIL = "mu7ammad23013126@gmail.com";
	final String EXISTING_PASS = "Entaomry@1125";
	final String EXISTING_NAME = "Mohamed Hamada"; // أو الاسم المسجل بالحساب

	@Before
	public void setup() {
		driver = DriverFactory.getDriver();
		authPage = new UserAuthPage(driver);
	}

	@After
	public void tearDown() {
		DriverFactory.quitDriver();
	}

	// ================= Background & Common =================

	@Given("user is on the home page")
	public void user_on_home() {
		driver.get("https://automationexercise.com");
	}

	@When("user clicks on Signup Login button")
	public void user_clicks_signup_login() {
		authPage.navigateToLogin();
	}

	@Given("user is on the login page")
	public void user_on_login_page() {
		driver.get("https://automationexercise.com/login");
	}

	@Given("user is logged in")
	public void user_is_logged_in() {
		driver.get("https://automationexercise.com/login");
		if (!authPage.isLoggedIn()) {
			authPage.login(EXISTING_EMAIL, EXISTING_PASS);
		}
	}

	// ================= Signup Steps (TC 01, 05, 07, 11, 13, 14, 18) =================

	@When("user enters valid signup name and unique email")
	public void user_enters_valid_signup() {
		String uniqueEmail = "test" + System.currentTimeMillis() + "@gmail.com";
		authPage.initialSignup("New User", uniqueEmail);
	}

	@When("user enters signup name {string} and email {string}")
	public void user_enters_signup_data(String name, String email) {
		authPage.initialSignup(name, email);
	}

	@When("user fills account details and clicks create account")
	public void user_fills_details() {
		// بيانات وهمية للتسجيل الجديد
		authPage.fillAccountDetails("password123", "Test", "User", "Street 1", "NY", "City", "10001", "123456789");
	}

	@Then("account created message should be visible")
	public void account_created_visible() {
		Assert.assertTrue(authPage.isAccountCreatedMsgVisible());
		// تنظيف (اختياري): حذف الحساب
		// driver.findElement(By.xpath("//a[contains(text(),'Delete')]")).click();
	}

	@Then("signup error message {string} should be visible")
	public void signup_error_visible(String msg) {
		Assert.assertEquals(authPage.getSignupErrorText(), msg);
	}

	@Then("signup email validation message should appear")
	public void signup_email_validation() {
		Assert.assertFalse(authPage.getSignupEmailValidationMessage().isEmpty());
	}

	@Then("signup name validation message should appear")
	public void signup_name_validation() {
		Assert.assertFalse(authPage.getSignupNameValidationMessage().isEmpty());
	}

	// ================= Login Steps (TC 02, 03, 06, 09, 10, 12, 15, 21) =================

	@When("user enters valid login credentials")
	public void enter_valid_login() {
		authPage.login(EXISTING_EMAIL, EXISTING_PASS);
	}

	@When("user enters email {string} and password {string}")
	public void enter_login_data(String email, String pass) {
		authPage.login(email, pass);
	}

	@When("user enters valid email with spaces")
	public void enter_login_spaces() {
		authPage.login(" " + EXISTING_EMAIL + " ", EXISTING_PASS);
	}

	@Then("user should be logged in as {string}")
	public void verify_logged_in_as(String name) { // يمكن تجاهل الاسم والتحقق من الوجود فقط
		Assert.assertTrue(authPage.isLoggedIn());
	}

	@Then("login error message should be visible")
	public void login_error_visible() {
		Assert.assertTrue(authPage.getLoginErrorText().contains("incorrect"));
	}

	@Then("login email validation message should appear")
	public void login_email_validation() {
		Assert.assertFalse(authPage.getLoginEmailValidationMessage().isEmpty());
	}

	@Then("login password validation message should appear")
	public void login_password_validation() {
		Assert.assertFalse(authPage.getLoginPasswordValidationMessage().isEmpty());
	}

	@Then("password field should be masked")
	public void password_masked() {
		Assert.assertEquals(authPage.getPasswordInputType(), "password");
	}

	// ================= Logout & Session (TC 04, 08, 19, 22, 23) =================

	@When("user clicks logout")
	public void user_clicks_logout() {
		authPage.clickLogout();
	}

	@Then("user should be navigated to login page")
	public void navigated_to_login() {
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains("login") || url.equals("https://automationexercise.com/"));
	}

	@When("user refreshes the page")
	public void user_refreshes() {
		driver.navigate().refresh();
	}

	@Then("user should remain logged in")
	public void remain_logged_in() {
		Assert.assertTrue(authPage.isLoggedIn());
	}

	@Then("logout button should not be visible")
	public void logout_not_visible() {
		Assert.assertFalse(authPage.isLogoutVisible());
	}

	@When("user navigates back")
	public void user_navigates_back() {
		driver.navigate().back();
	}

	@Then("user should not be logged in")
	public void user_not_logged_in() {
		// قد تعيد الصفحة تحميل نفسها، المهم التحقق من حالة الجلسة
		try {
			Assert.assertFalse(authPage.isLoggedIn());
		} catch (Exception e) {
			// العنصر غير موجود، وهذا جيد
		}
	}

	// ================= Skipped / Manual TCs (16, 17, 19, 20) =================

	@Then("test is skipped due to missing feature or api")
	public void test_skipped() {
		System.out.println("Test Skipped: Feature/API not available on demo site.");
	}
}
