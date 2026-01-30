
package br.com.luana.qa.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {}

    public static WebDriver getDriver() {
        WebDriver d = DRIVER.get();
        if (d == null) throw new IllegalStateException("Driver não inicializado no thread atual.");
        return d;
    }

    public static void initDriver(String browser, boolean headless) {
        if (DRIVER.get() != null) return;

        WebDriver driver;
        switch (browser == null ? "" : browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions ff = new FirefoxOptions();
                if (headless) ff.addArguments("-headless");
                driver = new FirefoxDriver(ff);
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions ch = new ChromeOptions();
                if (headless) ch.addArguments("--headless=new");
                ch.addArguments("--window-size=1920,1080", "--disable-gpu", "--no-sandbox");
                driver = new ChromeDriver(ch);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(
                ConfigManager.getInt("implicitWaitSeconds")));
        if (!headless) {
            try { driver.manage().window().maximize(); } catch (Exception ignored) {}
        }
        DRIVER.set(driver);
    }

    public static void quitDriver() {
        WebDriver d = DRIVER.get();
        if (d != null) {
            d.quit();
            DRIVER.remove();
        }
    }

    public static byte[] takeScreenshot() {
        WebDriver d = DRIVER.get();
        if (d == null) return new byte[0];
        try {
            return ((TakesScreenshot) d).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            return new byte[0];
        }
    }
}
