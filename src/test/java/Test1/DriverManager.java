package Test1;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DriverManager {
    private static WebDriver driver;

    public static WebDriver getDriverChrome() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        } //Нашел баг, поэтому не использовал
        return driver;
    }

    public static WebDriver getDriverFirefox() {
        if (driver == null) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
            driver.manage().window().maximize();
        }
        return driver;
    }


    public static void quitDriver() {
        driver.quit();
        driver = null;
    }

    public static void closeCookieBanner(WebDriver driver) {
        new WebDriverWait(driver, Constants.WAIT_TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(
                        By.className(Constants.COOKIE_BANNER_BUTTON_CLASS)
                )).click();
    }



}