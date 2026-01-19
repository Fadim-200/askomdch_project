package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.CartPage;
import pages.ProductPage;

public class CartSteps {
    private final ProductPage product = new ProductPage(DriverFactory.getDriver());
    private final CartPage cart = new CartPage(DriverFactory.getDriver());

    @When("I add the product to the cart")
    public void add_to_cart() {
        product.addToCart();
    }

    @When("I open the cart page")
    public void open_cart() {
        cart.open();
    }

    @Then("I should see the cart totals section")
    public void see_totals() {
        Assert.assertTrue(cart.hasTotals());
    }
}
