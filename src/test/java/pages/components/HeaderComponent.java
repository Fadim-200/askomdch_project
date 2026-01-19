package pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HeaderComponent {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public HeaderComponent(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private By menuItem(String label) {
        return By.xpath("//a[normalize-space()='" + label + "']");
    }

    public void goTo(String label) {
        driver.findElement(menuItem(label)).click();
    }
}
