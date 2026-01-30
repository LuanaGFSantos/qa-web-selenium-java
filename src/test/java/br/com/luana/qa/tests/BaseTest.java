
package br.com.luana.qa.tests;

import br.com.luana.qa.core.ConfigManager;
import br.com.luana.qa.core.DriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseTest {

    protected String baseUrl;

    @BeforeEach
    void setUp() {
        String browser  = System.getProperty("browser",  ConfigManager.get("defaultBrowser"));
        boolean headless = Boolean.parseBoolean(System.getProperty("headless",
                String.valueOf(ConfigManager.getBoolean("headless"))));

        DriverFactory.initDriver(browser, headless);
        baseUrl = ConfigManager.get("baseUrl");
    }

    @AfterEach
    void tearDown() {
        DriverFactory.quitDriver();
    }
}
