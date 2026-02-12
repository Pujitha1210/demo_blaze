package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private static WebDriver driver;
//    static ChromeOptions options = new ChromeOptions();

    public static void initDriver() {
        if (driver == null) {
//        	options.addArguments("--headless=false");  // Disable headless mode to avoid CAPTCHA
//        	WebDriver driver = new ChromeDriver(options);
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
