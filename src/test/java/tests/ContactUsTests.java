package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.WebDriverWait; // لإضافة فئة الانتظار
import org.openqa.selenium.support.ui.ExpectedConditions; // لإضافة شروط الانتظار
import java.time.Duration; // لتحديد مدة الانتظار
import org.openqa.selenium.By;


import pages.ContactUsPage;

public class ContactUsTests {
    private WebDriver driver;
    private ContactUsPage contactUsPage;
    private final String BASE_URL = "https://automationexercise.com/contact_us";

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL);
        contactUsPage = new ContactUsPage(driver);
    }



    // TC-CU-01:
    @Test
    public void testSuccessfulContactFormSubmission() {
        contactUsPage.enterName("Valid Name");
        contactUsPage.enterEmail("valid.email@test.com");
        contactUsPage.enterSubject("Test Subject");
        contactUsPage.enterMessage("This is a test message.");
        contactUsPage.clickSubmit();

        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5)); // انتظار قصير لظهور الـ Alert
            waitAlert.until(ExpectedConditions.alertIsPresent());

            Alert alert = driver.switchTo().alert();

            String alertText = alert.getText();
            System.out.println("Alert text found: " + alertText);
            alert.accept();

        } catch (Exception e) {
            System.out.println("No alert was detected or an issue occurred while handling it: " + e.getMessage());
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By statusMessageLocator = By.cssSelector("div[class=\"status alert alert-success\"]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(statusMessageLocator));
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains("Success!"),
                "Success! Your details have been submitted successfully.");
    }

    // TC-CU-02:
    @Test
    public void testEmptyNameField() {
        contactUsPage.enterEmail("test@test.com");
        contactUsPage.enterSubject("Subject");
        contactUsPage.enterMessage("Message");
        contactUsPage.clickSubmit();

        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());

            driver.switchTo().alert().accept();

        } catch (Exception e) {
        }
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains("required"),
                "ERROR: The Name field should be required, but the form submitted successfully.");
    }

    // TC-CU-03:
    @Test
    public void testInvalidEmailFormat() {
        contactUsPage.enterName("Name");
        contactUsPage.enterEmail("invalid-email");
        contactUsPage.enterSubject("Subject");
        contactUsPage.enterMessage("Message");
        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());

            driver.switchTo().alert().accept();

        } catch (Exception e) {
        }
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains("Success!"), "Success! Your details have been submitted successfully.");
    }

    // TC-CU-04:
    @Test
    public void testEmptyMessageField() {
        contactUsPage.enterName("Name");
        contactUsPage.enterEmail("test@test.com");
        contactUsPage.enterSubject("Subject");
        contactUsPage.enterMessage("");
        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());

            driver.switchTo().alert().accept();

        } catch (Exception e) {
        }
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains("required"),
                "ERROR: The Message field should be required, but the form submitted successfully.");
    }

    // TC-CU-05:
    @Test
    public void testValidFileUpload() {
        contactUsPage.enterName("File User");
        contactUsPage.enterEmail("file@upload.com");
        contactUsPage.enterSubject("File Upload Test");
        contactUsPage.enterMessage("Testing valid file upload.");


        String absoluteFilePath = "C:\\Users\\Hosopa\\Downloads";
        contactUsPage.uploadFile(absoluteFilePath);

        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());

            driver.switchTo().alert().accept();

        } catch (Exception e) {
        }
        String actualStatusMessage = contactUsPage.getFormStatusMessage();

        Assert.assertFalse(actualStatusMessage.contains("Success! Your details have been submitted successfully."),
                "BUG FOUND: Form submitted successfully even when an invalid file path/folder was provided. Expected validation error.");
    }


    // TC-CU-06:
    @Test
    public void testOverSizedFileUpload() {
        contactUsPage.enterName("Large File User");
        contactUsPage.enterEmail("large@upload.com");
        contactUsPage.enterSubject("Large File Test");
        contactUsPage.enterMessage("Testing oversized file upload.");


        String largeFilePath = "C:\\Users\\Hosopa\\Downloads";
        contactUsPage.uploadFile(largeFilePath);

        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());

            driver.switchTo().alert().accept();

        } catch (Exception e) {
        }
        String actualStatusMessage = contactUsPage.getFormStatusMessage();

        Assert.assertFalse(actualStatusMessage.contains("Success! Your details have been submitted successfully."),
                "BUG FOUND: Form submitted successfully despite providing an oversized/invalid file. Expected file size validation error.");
    }

    // TC-CU-07:
    @Test
    public void testEmptyEmailField() {
        contactUsPage.enterName("Name");
        contactUsPage.enterSubject("Subject");
        contactUsPage.enterMessage("Message");
        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());

            driver.switchTo().alert().accept();

        } catch (Exception e) {
        }
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains("required"), "Email field should show validation error.");
    }

    // TC-CU-08:
    @Test
    public void testSpecialCharsInName() {
        contactUsPage.enterName("!@#$");
        contactUsPage.enterEmail("test@test.com");
        contactUsPage.enterSubject("Subject");
        contactUsPage.enterMessage("Message");
        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());

            driver.switchTo().alert().accept();

        } catch (Exception e) {
        }
        String actualStatusMessage = contactUsPage.getFormStatusMessage();
        Assert.assertFalse(actualStatusMessage.contains("Success! Your details have been submitted successfully."),
                "BUG FOUND: Form submitted successfully with special characters only in the Name field. Expected validation error.");
    }


    // TC-CU-09:
    @Test
    public void testSpaceOnlyInMessage() {
        contactUsPage.enterName("Name");
        contactUsPage.enterEmail("test@test.com");
        contactUsPage.enterSubject("Subject");
        contactUsPage.enterMessage(" ");
        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
        }

        String actualStatusMessage = contactUsPage.getFormStatusMessage();
        Assert.assertFalse(actualStatusMessage.contains("Success! Your details have been submitted successfully."),
                "BUG FOUND: Form submitted successfully with only whitespace in the Message field. Expected validation error (e.g., 'Must not be blank').");
    }
    // TC-CU-10:
    @Test
    public void testAlphabeticName() {
        contactUsPage.enterName("TOMA");
        contactUsPage.enterEmail("toma@test.com");
        contactUsPage.enterSubject("Subject");
        contactUsPage.enterMessage("Message");
        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By statusMessageLocator = By.cssSelector("div[class=\"status alert alert-success\"]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(statusMessageLocator));
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains("Success! Your details have been submitted successfully."),
                "Success! Your details have been submitted successfully.");
    }

    // TC-CU-11:
    @Test
    public void testOverlengthMessage() {
        String longMessage = "A".repeat(5000);
        contactUsPage.enterName("Name");
        contactUsPage.enterEmail("test@test.com");
        contactUsPage.enterSubject("Subject");
        contactUsPage.enterMessage(longMessage);
        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
        }
        String actualStatusMessage = contactUsPage.getFormStatusMessage();
        Assert.assertFalse(actualStatusMessage.contains("Success! Your details have been submitted successfully."),
                "BUG FOUND: Form submitted successfully despite entering an excessively long message (5000 chars). Expected length validation error.");
    }

    // TC-CU-12:
    @Test
    public void testNumericInName() {
        contactUsPage.enterName("0249");
        contactUsPage.enterEmail("test@test.com");
        contactUsPage.enterSubject("Subject");
        contactUsPage.enterMessage("Message");
        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
        }
        String actualStatusMessage = contactUsPage.getFormStatusMessage();
        Assert.assertFalse(actualStatusMessage.contains("Success! Your details have been submitted successfully."),
                "BUG FOUND: Form submitted successfully with numeric characters only in the Name field. Expected format validation error.");
    }

    // TC-CU-13:
    @Test
    public void testSpecialAlphabeticInName() {
        contactUsPage.enterName("سيف");
        contactUsPage.enterEmail("arabic@test.com");
        contactUsPage.enterSubject("Subject");
        contactUsPage.enterMessage("Message");
        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By statusMessageLocator = By.cssSelector("div[class=\"status alert alert-success\"]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(statusMessageLocator));
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains("Success! Your details have been submitted successfully."),
                "Success! Your details have been submitted successfully.");
    }

    // TC-CU-14:
    @Test
    public void testAlphabeticSubject() {
        contactUsPage.enterName("Name");
        contactUsPage.enterEmail("test@test.com");
        contactUsPage.enterSubject("Valid Subject");
        contactUsPage.enterMessage("Message");
        contactUsPage.clickSubmit();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By statusMessageLocator = By.cssSelector("div[class=\"status alert alert-success\"]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(statusMessageLocator));
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains("Success! Your details have been submitted successfully."),
                "Success! Your details have been submitted successfully.");
    }

    // TC-CU-15:
    @Test
    public void testSuccessfulSubscription() {
        contactUsPage.enterSubscriptionEmail("valid@subscribe.com");
        contactUsPage.clickSubscribe();
        Assert.assertTrue(contactUsPage.getSubscriptionStatusMessage().contains("Success"),
                "Subscription should be successful.");
    }

    // TC-CU-16:
    @Test
    public void testSubscriptionInvalidEmailFormat() {
        contactUsPage.enterSubscriptionEmail("invalid-email-format");
        contactUsPage.clickSubscribe();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
        }

        String actualStatusMessage = contactUsPage.getSubscriptionStatusMessage();
        Assert.assertTrue(actualStatusMessage.contains("Invalid email format"),
                "Subscription should fail due to invalid email format and display the correct error message.");
    }

    // TC-CU-17:
    @Test
    public void testSubscriptionEmptyEmail() {

        Assert.assertTrue(contactUsPage.isSubscriptionEmailFieldRequired(),
                "Subscription email field must have the 'required' HTML attribute.");
    }
    // TC-CU-18:
    @Test
    public void testSubscriptionAlreadyRegisteredEmail() {
        contactUsPage.enterSubscriptionEmail("already@registered.com"); // يجب التأكد من أن هذا البريد مُسجل فعلاً
        contactUsPage.clickSubscribe();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
        }
        String expectedErrorPart = "already registered";
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains(expectedErrorPart),
                "Subscription should fail for a registered email and display the correct error.");
    }

    // TC-CU-19:
    @Test
    public void testSubscriptionUppercaseEmail() {
        contactUsPage.enterSubscriptionEmail("UPPERCASE@TEST.COM");
        contactUsPage.clickSubscribe();
        try {
            WebDriverWait waitAlert = new WebDriverWait(driver, Duration.ofSeconds(5));
            waitAlert.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
        }
        String actualStatusMessage = contactUsPage.getFormStatusMessage();
        Assert.assertFalse(actualStatusMessage.contains("success"),
                "BUG FOUND: Subscription FAILED with uppercase email. Expected successful submission as per email standards.");
    }
    // TC-CU-20:
    @Test
    public void testSubscriptionLeadingSpaceEmail() {
        contactUsPage.enterSubscriptionEmail(" test@test.com");
        contactUsPage.clickSubscribe();
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains("invalid email"),
                "Subscription should fail due to leading space in email."); // النتيجة: PASS إذا ظهرت رسالة الخطأ
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
