package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonNavSteps {

    private final WebDriver driver = DriverFactory.getDriver();
    private final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    // Stable: header nav link to account
    private final By accountNavLink = By.cssSelector("a[href*='/account/'], a[href*='/my-account/'], a[href*='account']");

    @Given("I am on any page of AskomDch website")
    public void i_am_on_any_page_of_askom_dch_website() {
        driver.get("https://askomdch.com/");
        wait.until(ExpectedConditions.presenceOfElementLocated(accountNavLink));
    }

    @When("I click on the {string} link in the navigation bar")
    public void i_click_on_the_link_in_the_navigation_bar(String link) {
        if (!"Account".equalsIgnoreCase(link)) {
            Assert.fail("Unsupported nav link: " + link);
        }
        wait.until(ExpectedConditions.elementToBeClickable(accountNavLink)).click();
    }
}
