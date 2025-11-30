package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.ContactUsPage;
import utils.DriverFactory;

import java.util.List;
import java.util.Map;

public class contactUsSteps {

    private ContactUsPage contactUsPage = new ContactUsPage(DriverFactory.getDriver());
    @Given("the user is on the Contact Us page")
    public void the_user_is_on_the_contact_us_page() {
        contactUsPage.navigateToContactUsPage();
    }
    @When("the user enters valid details using table:")
    public void the_user_enters_valid_details_using_table(DataTable dataTable) {
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        contactUsPage.enterName(data.get("Name"));
        contactUsPage.enterEmail(data.get("Email"));
        contactUsPage.enterSubject(data.get("Subject"));
        contactUsPage.enterMessage(data.get("Message"));
    }
    @When("the user fills valid Name, Email, Subject, and Message")
    public void the_user_fills_valid_name_email_subject_and_message() {
        contactUsPage.enterName("Default Name");
        contactUsPage.enterEmail("default@mail.com");
        contactUsPage.enterSubject("Default Subject");
        contactUsPage.enterMessage("Default Message");
    }

    @And("leaves the file upload field empty")
    public void leaves_the_file_upload_field_empty() {
    }
    @When("the user leaves the Name field empty")
    public void the_user_leaves_the_name_field_empty() {
        contactUsPage.enterName("");
    }

    @When("the user leaves the Email field empty")
    public void the_user_leaves_the_email_field_empty() {
        contactUsPage.enterEmail("");
    }


    @When("the user fills all fields except Message")
    public void the_user_fills_all_fields_except_message() {
        contactUsPage.enterName("Valid");
        contactUsPage.enterEmail("valid@test.com");
        contactUsPage.enterSubject("Valid");
        contactUsPage.enterMessage("");
    }

    @And("fills all other fields with valid data")
    public void fills_all_other_fields_with_valid_data() {
        contactUsPage.enterEmail("valid@test.com");
        contactUsPage.enterSubject("Valid");
        contactUsPage.enterMessage("Valid message");
    }

    @When("the user enters {string} in the Email field")
    public void the_user_enters_in_the_email_field(String email) {
        contactUsPage.enterEmail(email);
        contactUsPage.enterName("Valid"); // للحالات السلبية، نملأ الحقول الأخرى
        contactUsPage.enterSubject("Valid");
        contactUsPage.enterMessage("Valid");
    }

    @When("the user enters only spaces {string} in the Message field")
    public void the_user_enters_only_spaces_in_the_message_field(String spaces) {
        contactUsPage.enterMessage(spaces);
    }

    @When("the user enters Name as {string}")
    public void the_user_enters_name_as(String name) {
        contactUsPage.enterName(name);
    }

    @When("the user enters a very long name \\(more than 200 characters)")
    public void the_user_enters_a_very_long_name_more_than_200_characters() {
        contactUsPage.enterName("A".repeat(250)); // تجاوز الحد الأقصى
    }

    @When("the user enters {string} in Subject field")
    public void the_user_enters_in_subject_field(String subject) {
        contactUsPage.enterSubject(subject);
    }

    @When("the user tests the following invalid emails one by one:")
    public void the_user_tests_the_following_invalid_emails_one_by_one(DataTable dataTable) {
        List<String> invalidEmails = dataTable.asList();
        for (String email : invalidEmails) {
            contactUsPage.enterEmail(email);
            contactUsPage.clickSubmit();
        }
    }

    @And("clicks Submit")
    public void clicks_submit() {
        contactUsPage.clickSubmit();
    }
    @Then("the form should be submitted successfully")
    public void the_form_should_be_submitted_successfully() {
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains("Success"), "Form did not submit successfully.");
    }

    @Then("a confirmation message {string} should appear")
    public void a_confirmation_message_should_appear(String expectedMessage) {
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains(expectedMessage), "Confirmation message is incorrect.");
    }

    @Then("the form should not be submitted")
    public void the_form_should_not_be_submitted() {
        Assert.assertFalse(contactUsPage.getFormStatusMessage().contains("Success"), "Form was submitted unexpectedly.");
    }

    @Then("the system should display a message {string}")
    public void the_system_should_display_a_message(String expectedError) {
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains(expectedError),
                "Expected error message not found: " + expectedError);
    }

    @Then("the system should show an error message {string}")
    public void the_system_should_show_an_error_message(String expectedError) {
        Assert.assertTrue(contactUsPage.getFormStatusMessage().contains(expectedError),
                "Expected error message not found: " + expectedError);
    }

    @Then("prevent submission")
    public void prevent_submission() {
        Assert.assertFalse(contactUsPage.getFormStatusMessage().contains("Success"), "Submission was not prevented.");
    }

    @Then("the system should either trim input or show an error")
    public void the_system_should_either_trim_input_or_show_an_error() {
        // يتطلب هذا توثيق السلوك في النظام (فحص حقل الإدخال أو رسالة الخطأ)
        String actualMessage = contactUsPage.getFormStatusMessage();
        String actualName = contactUsPage.getNameFieldValue(); // دالة جديدة لقراءة قيمة الحقل

        boolean validationPassed = actualMessage.contains("Error") || actualName.length() <= 200;
        Assert.assertTrue(validationPassed, "Neither trimming nor error occurred for long name.");
    }

    @Then("the system should reject all invalid formats")
    public void the_system_should_reject_all_invalid_formats() {
    }

    @Then("And display {string} for each attempt")
    public void and_display_for_each_attempt(String expectedError) {
    }
    @Given("the user is on the Homepage Subscription section")
    public void the_user_is_on_the_homepage_subscription_section() {
        contactUsPage.navigateToHomePage();
    }

    @When("the user enters a valid email such as {string} in the subscription box")
    public void the_user_enters_a_valid_email_such_as_in_the_subscription_box(String email) {
        contactUsPage.enterSubscriptionEmail(email);
    }

    @When("the user enters an invalid email such as {string}")
    public void the_user_enters_an_invalid_email_such_as(String invalidEmail) {
        contactUsPage.enterSubscriptionEmail(invalidEmail);
    }

    @When("the user leaves the email field empty")
    public void the_user_leaves_the_email_field_empty() {
        contactUsPage.enterSubscriptionEmail("");
    }

    @When("the user enters {string}")
    public void the_user_enters(String email) {
        contactUsPage.enterSubscriptionEmail(email);
    }

    @And("clicks the Subscribe button")
    public void clicks_the_subscribe_button() {
        contactUsPage.clickSubscribe();
    }

    @Then("the system should display the message {string}")
    public void the_system_should_display_the_message(String expectedMessage) {
        Assert.assertTrue(contactUsPage.getSubscriptionStatusMessage().contains(expectedMessage),
                "Subscription status message not found: " + expectedMessage);
    }

    @Then("the email should be recorded for future newsletters")
    public void the_email_should_be_recorded_for_future_newsletters() {

    }

    @Then("no subscription should be recorded")
    public void no_subscription_should_be_recorded() {
        Assert.assertFalse(contactUsPage.getSubscriptionStatusMessage().contains("success"),
                "Subscription occurred unexpectedly.");
    }

    @Then("the subscription process should not proceed")
    public void the_subscription_process_should_not_proceed() {
        Assert.assertFalse(contactUsPage.getSubscriptionStatusMessage().contains("success"),
                "Subscription proceeded unexpectedly.");
    }

    @Then("the user should not be subscribed")
    public void the_user_should_not_be_subscribed() {
        Assert.assertFalse(contactUsPage.getSubscriptionStatusMessage().contains("success"),
                "Subscription occurred unexpectedly.");
    }
}

}
