package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    By emptyCartMsg = By.cssSelector("p.cart-empty");
    By returnToShop = By.cssSelector("a.button.wc-backward");

    By cartTable = By.cssSelector("table.shop_table.cart");
    By cartItemRows = By.cssSelector("table.shop_table.cart tbody tr.cart_item");
    By updateCartBtn = By.cssSelector("button[name='update_cart']");
    By totals = By.cssSelector(".cart_totals");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void open() { loadUrl("https://askomdch.com/cart/"); }

    public boolean isEmpty() { return driver.findElements(emptyCartMsg).size() > 0; }
    public boolean hasItemsTable() { return driver.findElements(cartTable).size() > 0; }
    public boolean hasTotals() { return driver.findElements(totals).size() > 0; }


}
