package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountPage extends BasePage {

    public static final String ACCOUNT_URL = "https://askomdch.com/account/";

    // ===== Login =====
    private final By loginForm = By.cssSelector("form.login, form.woocommerce-form-login");
    private final By loginUsername = By.id("username");
    private final By loginPassword = By.id("password");
    private final By loginButton = By.cssSelector("button[name='login']");

    // ===== Register =====
    private final By registerForm = By.cssSelector("form.register, form.woocommerce-form-register");
    private final By regUsername = By.id("reg_username");
    private final By regEmail = By.id("reg_email");
    private final By regPassword = By.id("reg_password");
    private final By registerButton = By.cssSelector("button[name='register']");

    // ===== Notices / State =====
    private final By noticesWrapper = By.cssSelector(".woocommerce-notices-wrapper");
    private final By errorNotice = By.cssSelector("ul.woocommerce-error");
    private final By successNotice = By.cssSelector(".woocommerce-message");

    // Logged-in / dashboard evidence
    private final By myAccountContent = By.cssSelector(".woocommerce-MyAccount-content");
    private final By dashboardNavLink = By.cssSelector(".woocommerce-MyAccount-navigation a[href*='dashboard']");
    private final By activeNavLink = By.cssSelector(".woocommerce-MyAccount-navigation li.is-active a");
    private final By logoutLink = By.cssSelector(".woocommerce-MyAccount-navigation a[href*='customer-logout'], a[href*='customer-logout']");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    // ---------- Navigation / Load ----------
    public void openAccountDirect() {
        loadUrl(ACCOUNT_URL);
        waitForAccountPage();
    }

    public void waitForAccountPage() {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(loginForm),
                ExpectedConditions.visibilityOfElementLocated(registerForm)
        ));
    }

    // ---------- Login actions ----------
    public void typeLoginUsername(String username) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(loginUsername));
        el.clear();
        el.sendKeys(username);
    }

    public void typeLoginPassword(String password) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(loginPassword));
        el.clear();
        el.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        waitAfterSubmit();
    }

    public void login(String username, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginForm));
        typeLoginUsername(username);
        typeLoginPassword(password);
        clickLogin();
    }

    // ---------- Registration actions ----------
    public void typeRegisterUsername(String username) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(regUsername));
        el.clear();
        el.sendKeys(username);
    }

    public void typeRegisterEmail(String email) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(regEmail));
        el.clear();
        el.sendKeys(email);
    }

    public void typeRegisterPassword(String password) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(regPassword));
        el.clear();
        el.sendKeys(password);
    }

    public void register(String username, String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(registerForm));
        typeRegisterUsername(username);
        typeRegisterEmail(email);
        typeRegisterPassword(password);
        clickRegister();
    }

    /**
     * Critical:
     * Disable HTML5 validation so that your expected WooCommerce server-side messages appear.
     */
    private void disableHtml5ValidationOnRegisterForm() {
        if (driver.findElements(registerForm).isEmpty()) return;
        WebElement form = driver.findElement(registerForm);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].setAttribute('novalidate','novalidate');", form
        );
    }

    public void clickRegister() {
        disableHtml5ValidationOnRegisterForm();
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
        waitAfterSubmit();
    }

    // ---------- After submit wait ----------
    private void waitAfterSubmit() {
        // Don’t wait only for notices; success redirects into MyAccount content.
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        shortWait.until(d ->
                !d.findElements(noticesWrapper).isEmpty()
                        || !d.findElements(myAccountContent).isEmpty()
        );
    }

    // ---------- Errors / success ----------
    public String getErrorText() {
        if (driver.findElements(errorNotice).isEmpty()) return "";
        return driver.findElement(errorNotice).getText().trim();
    }

    public boolean hasErrorContaining(String expected) {
        return getErrorText().toLowerCase().contains(expected.toLowerCase());
    }

    public boolean hasSuccessNotice() {
        return !driver.findElements(successNotice).isEmpty();
    }

    // ---------- Dashboard / logged-in ----------
    public boolean isOnDashboard() {
        if (driver.findElements(myAccountContent).isEmpty()) return false;

        if (!driver.findElements(activeNavLink).isEmpty()) {
            String active = driver.findElement(activeNavLink).getText().trim().toLowerCase();
            if (active.contains("dashboard")) return true;
        }

        return !driver.findElements(dashboardNavLink).isEmpty()
                || !driver.findElements(logoutLink).isEmpty();
    }
}
