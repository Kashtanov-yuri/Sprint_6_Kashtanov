package Test2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class MainPage {
    private static WebDriver driver;

    private final By headerOrderButton = By.xpath("//div[contains(@class, 'Header')]//button[text()='Заказать']"); //Верхняя кнопка заказать
    private final By footerOrderButton = By.xpath("//div[contains(@class, 'Home_FinishButton')]//button[text()='Заказать']"); // Нижняя кнопка Заказать


    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickHeaderOrderButton() {
        driver.findElement(headerOrderButton).click();
    }

    public void clickFooterOrderButton() {
        driver.findElement(footerOrderButton).click();
    }

    public void scrollToFooterOrderButton() {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView();",
                driver.findElement(footerOrderButton));
    }
}
