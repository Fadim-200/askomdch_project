package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.ProductPage;
import pages.StorePage;

import java.math.BigDecimal;
import java.util.List;

public class StoreSteps {

    private final StorePage store = new StorePage(DriverFactory.getDriver());
    private final ProductPage product = new ProductPage(DriverFactory.getDriver());

    // Background
    @Given("I am on the store page")
    public void i_am_on_the_store_page() {
        store.open();
    }

    // Scenario: grid
    @Then("I should see a list of products")
    public void i_should_see_a_list_of_products() {
        Assert.assertTrue("No products found on store page", store.productCount() > 0);
    }

    @Then("each product should show name and price")
    public void each_product_should_show_name_and_price() {
        Assert.assertTrue("Some products are missing name or price", store.eachProductHasNameAndPrice());
    }

    // Scenario Outline: filter by price
    @When("I filter products by price from {int} to {int}")
    public void i_filter_products_by_price_from_to(int min, int max) {
        store.filterByPrice(min, max);
    }

    @Then("all displayed product prices should be between {int} and {int}")
    public void all_displayed_product_prices_should_be_between(int min, int max) {
        BigDecimal minBd = BigDecimal.valueOf(min);
        BigDecimal maxBd = BigDecimal.valueOf(max);

        List<BigDecimal> prices = store.getDisplayedProductPricesEffective();
        Assert.assertFalse("No prices found after filtering", prices.isEmpty());

        for (BigDecimal price : prices) {
            Assert.assertTrue("Price " + price + " is < min " + minBd, price.compareTo(minBd) >= 0);
            Assert.assertTrue("Price " + price + " is > max " + maxBd, price.compareTo(maxBd) <= 0);
        }
    }

    // Scenario: open product
    @When("I open the first product in the list")
    public void i_open_the_first_product_in_the_list() {
        store.openFirstProduct();
    }

    @Then("I should see the product name")
    public void i_should_see_the_product_name() {
        Assert.assertTrue("Product name not visible", product.nameVisible());
    }

    @Then("I should see the product price")
    public void i_should_see_the_product_price() {
        Assert.assertTrue("Product price not visible", product.priceVisible());
    }
}
