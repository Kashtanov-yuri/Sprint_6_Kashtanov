package Test2;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import static Test1.Constants.WAIT_TIMEOUT;

public class OrderPage {
    private final WebDriver driver;

    private final By nameField = By.xpath(".//input[@placeholder='* Имя']");// Поле Имя
    private final By lastNameField = By.xpath(".//input[@placeholder='* Фамилия']");// Поле Фамилия
    private final By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");// Поле Адрес
    private final By metroField = By.xpath(".//input[@placeholder='* Станция метро']");// Список Метро
    private final By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");// Поле Телефон
    private final By furtherButton = By.xpath("//button[contains(@class, 'Button_Button__ra12g') and text()='Далее']"); //Кнопка "Далее"
    private final By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");//Дата
    private final By rentalPeriod = By.className("Dropdown-arrow"); //Период аренды
    private final By orderButton = By.xpath("/html/body/div/div/div[2]/div[3]/button[2]");//Кнопка "Заказать" во втором окне оформления (Не понимаю как улучшить локатор)
    private final By commentForTheCourier = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    private final By yesButton = By.xpath(".//button[text()='Да']"); // Кнопка да в окне оформления заказа
    private final By successModal = By.xpath(".//div[contains(text(), 'Заказ оформлен')]");// Окно оформленного заказа

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void setCustomerData(String name, String lastName, String address) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(addressField).sendKeys(address);
    }

    public void setMetroStation(String station) {
        driver.findElement(metroField).click();
        driver.findElement(By.xpath(String.format(".//div[text()='%s']", station))).click();
    }

    public void setContactData(String phone) {
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void setRentalData(String date, String period, String color, String comment) {
        driver.findElement(dateField).sendKeys(date);
        driver.findElement(rentalPeriod).click();
        driver.findElement(By.xpath(String.format(".//div[text()='%s']", period))).click();
        driver.findElement(By.id(color)).click();
        driver.findElement(commentForTheCourier).sendKeys(comment);
    }

    public void clickOrderButton() {
        new WebDriverWait(driver, WAIT_TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(orderButton)).click();
    }

    public void clickYesInModal() {
        new WebDriverWait(driver, WAIT_TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(yesButton)).click();
    }

    public void clickFurtherButton() {
        new WebDriverWait(driver, WAIT_TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(furtherButton)).click();

    }

    public boolean isOrderSuccessModalDisplayed() {
        return new WebDriverWait(driver, WAIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(successModal)).isDisplayed();
    }
}