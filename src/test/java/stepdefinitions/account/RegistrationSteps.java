package stepdefinitions.account;

import factory.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.AccountPage;

public class RegistrationSteps {

    private final AccountPage account = new AccountPage(DriverFactory.getDriver());

    @When("I enter {string} {string} and {string} in the registration form")
    public void enter_all_registration_fields(String username, String email, String password) {
        account.waitForAccountPage();
        account.register(username, email, password);
    }

    @When("I click the {string} button")
    public void click_named_button(String buttonName) {
        // In your feature this is "REGISTER". Registration already clicks in register(...) above,
        // but keep this for exact step mapping.
        if (!buttonName.equalsIgnoreCase("REGISTER")) {
            Assert.fail("Unsupported button: " + buttonName);
        }
        // If you prefer to keep click separate, change enter_all_registration_fields to only type fields.
        // For now, to avoid double submit, do nothing here.
    }

    @Then("I should be directed to Dashboard")
    public void should_be_directed_to_dashboard() {
        Assert.assertTrue(
                "Not directed to Dashboard. Error (if any): " + account.getErrorText(),
                account.isOnDashboard()
        );
    }

    // Negative registration steps (typed field-by-field)
    @When("I enter username {string} in registration form")
    public void enter_username_in_registration_form(String username) {
        account.waitForAccountPage();
        account.typeRegisterUsername(username);
    }

    @When("I enter email {string} in registration form")
    public void enter_email_in_registration_form(String email) {
        account.typeRegisterEmail(email);
    }

    @When("I enter password {string} in registration form")
    public void enter_password_in_registration_form(String password) {
        account.typeRegisterPassword(password);
    }

    @When("I click on Register button")
    public void click_on_register_button() {
        account.clickRegister();
    }

    @Then("I should see error {string}")
    public void i_should_see_error(String expectedMessage) {
        Assert.assertTrue(
                "Expected error containing: [" + expectedMessage + "] but got: [" + account.getErrorText() + "]",
                account.hasErrorContaining(expectedMessage)
        );
    }
}
