package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StorePage extends BasePage {

    private static final String URL = "https://askomdch.com/store/";

    // Grid
    private final By productCards = By.cssSelector("ul.products li.product");
    private final By productNameInCard = By.cssSelector("h2.woocommerce-loop-product__title, .woocommerce-loop-product__title");
    private final By productPriceInCard = By.cssSelector(".price");

    // First product link
    private final By firstProductLink = By.cssSelector("ul.products li.product a.woocommerce-LoopProduct-link");

    // Price Filter (classic WooCommerce)
    private final By minPriceInput = By.cssSelector("input[name='min_price'], #min_price");
    private final By maxPriceInput = By.cssSelector("input[name='max_price'], #max_price");
    private final By filterButton  = By.cssSelector(".price_slider_amount button");

    // Notice/result refresh helper
    private final By resultsCount = By.cssSelector("p.woocommerce-result-count");

    public StorePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        loadUrl(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(productCards));
    }

    public int productCount() {
        return driver.findElements(productCards).size();
    }

    public boolean eachProductHasNameAndPrice() {
        List<WebElement> cards = driver.findElements(productCards);
        if (cards.isEmpty()) return false;

        for (WebElement card : cards) {
            // name
            List<WebElement> names = card.findElements(productNameInCard);
            if (names.isEmpty() || names.get(0).getText().trim().isEmpty()) return false;

            // price (card may contain sale/regular markup)
            List<WebElement> prices = card.findElements(productPriceInCard);
            if (prices.isEmpty() || prices.get(0).getText().trim().isEmpty()) return false;
        }
        return true;
    }

    public void openFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProductLink)).click();
    }

    public void filterByPrice(int min, int max) {
        WebElement minEl = wait.until(ExpectedConditions.presenceOfElementLocated(minPriceInput));
        WebElement maxEl = wait.until(ExpectedConditions.presenceOfElementLocated(maxPriceInput));

        // Set via JS (these inputs can be hidden)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                minEl, String.valueOf(min));
        js.executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                maxEl, String.valueOf(max));

        wait.until(ExpectedConditions.elementToBeClickable(filterButton)).click();

        // Wait for refresh
        wait.until(ExpectedConditions.visibilityOfElementLocated(resultsCount));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productCards));
    }

    public List<BigDecimal> getDisplayedProductPricesEffective() {
        List<WebElement> cards = driver.findElements(productCards);
        List<BigDecimal> prices = new ArrayList<>();

        for (WebElement card : cards) {
            WebElement priceEl = card.findElement(productPriceInCard);

            // Prefer sale price if present
            List<WebElement> ins = priceEl.findElements(By.cssSelector("ins"));
            String txt = !ins.isEmpty() ? ins.get(0).getText() : priceEl.getText();

            BigDecimal money = parseMoney(txt);
            if (money != null) prices.add(money);
        }
        return prices;
    }

    private BigDecimal parseMoney(String raw) {
        if (raw == null) return null;

        Pattern p = Pattern.compile("(\\d{1,3}(?:[\\,\\s]\\d{3})*(?:\\.\\d{1,2})?|\\d+(?:\\.\\d{1,2})?)");
        Matcher m = p.matcher(raw.replace("\n", " "));
        if (!m.find()) return null;

        String num = m.group(1).replace(",", "").replace(" ", "");
        return new BigDecimal(num);
    }
}
