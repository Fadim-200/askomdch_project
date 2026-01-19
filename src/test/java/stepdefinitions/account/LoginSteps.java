package stepdefinitions.account;

import factory.DriverFactory;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.AccountPage;
import pages.BasePage;

public class LoginSteps {

    private final BasePage base = new BasePage(DriverFactory.getDriver());
    private final AccountPage account = new AccountPage(DriverFactory.getDriver());

    @Given("As I'm on the AskOmDch Landing page I navigate to account page")
    public void landing_to_account_page() {
        base.loadUrl("https://askomdch.com/");
        account.openAccountDirect();
    }

    @When("I enter valid credentials {string} and {string}")
    public void enter_valid_credentials(String username, String password) {
        account.login(username, password);
    }

    @Then("I get redirected to Dashboard Page")
    public void redirected_to_dashboard_page() {
        Assert.assertTrue(
                "Not redirected to Dashboard. Login error (if any): " + account.getErrorText(),
                account.isOnDashboard()
        );
    }

    // Negative login steps
    @When("I enter username {string} in login form")
    public void enter_username_in_login_form(String username) {
        account.waitForAccountPage();
        account.typeLoginUsername(username);
    }

    @When("I enter password {string} in login form")
    public void enter_password_in_login_form(String password) {
        account.typeLoginPassword(password);
    }

    @When("I click on Login button")
    public void click_on_login_button() {
        account.clickLogin();
    }

    @Then("I should see login error {string}")
    public void i_should_see_login_error(String expectedMessage) {
        Assert.assertTrue(
                "Expected login error containing: [" + expectedMessage + "] but got: [" + account.getErrorText() + "]",
                account.hasErrorContaining(expectedMessage)
        );
    }
}
