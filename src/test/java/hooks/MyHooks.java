package hooks;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class MyHooks {

    @Before
    public void before() {
        // default browser (or read from -Dbrowser)
        String browser = System.getProperty("browser", "chrome");
        DriverFactory.initializeDriver(browser);
    }

    @After
    public void after() {
        DriverFactory.quitDriver();
    }
}
