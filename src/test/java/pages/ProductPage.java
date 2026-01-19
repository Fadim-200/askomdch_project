package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {

    private final By title = By.cssSelector("h1.product_title");
    private final By price = By.cssSelector("p.price, span.price");
    private final By addToCartBtn = By.cssSelector("button.single_add_to_cart_button");


    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean nameVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).isDisplayed();
    }

    public boolean priceVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(price)).isDisplayed();
    }


    /** Adds the current product to the cart */
    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
    }
}
