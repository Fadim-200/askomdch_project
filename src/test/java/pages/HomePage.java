package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.components.HeaderComponent;

public class HomePage extends BasePage {

    By heroHeading = By.xpath("//h1[contains(normalize-space(),'Raining Offers')]");
    By featuredSection = By.xpath("//*[contains(normalize-space(),'Featured Products')]");
    By firstFeaturedProductLink = By.cssSelector("section ul.products li.product a.woocommerce-LoopProduct-link");
    By firstFeaturedAddToCart = By.cssSelector("section ul.products li.product a.button.add_to_cart_button");

    public final HeaderComponent header;

    public HomePage(WebDriver driver) {
        super(driver);
        this.header = new HeaderComponent(driver, wait);
    }

    public void open() {
        loadUrl("https://askomdch.com/");
    }

    public boolean heroVisible() {
        return driver.findElement(heroHeading).isDisplayed();
    }

    public boolean featuredVisible() {
        return driver.findElement(featuredSection).isDisplayed();
    }
}
