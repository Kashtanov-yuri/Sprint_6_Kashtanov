package Test2;

import Test1.Constants;
import Test1.DriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    @BeforeEach
    public void setUp() {
        driver = Test1.DriverManager.getDriverFirefox();
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        driver.get(Constants.BASE_URL);
        DriverManager.closeCookieBanner(driver);
    }

    @AfterEach
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Test
    public void createOrderViaHeaderButtonFirstData() {
        mainPage.clickHeaderOrderButton();
        fillOrderFormWithValidData();
        orderPage.clickOrderButton();
        orderPage.clickYesInModal();
        assertTrue(orderPage.isOrderSuccessModalDisplayed(),
                "Не отобразилось подтверждение успешного заказа");
    }

    @Test
    public void createOrderViaFooterButtonFirstData() {
        mainPage.scrollToFooterOrderButton();
        mainPage.clickFooterOrderButton();
        fillOrderFormWithValidData();
        orderPage.clickOrderButton();
        orderPage.clickYesInModal();
        assertTrue(orderPage.isOrderSuccessModalDisplayed());
    }

    private void fillOrderFormWithValidData() {
        orderPage.setCustomerData("Каштанов", "Юрий", "Калатушкино 6");
        orderPage.setMetroStation("Сокольники");
        orderPage.setContactData("+79111111111");
        orderPage.clickFurtherButton();
        orderPage.setRentalData("25.08.2025", "трое суток", "black", "Позвонить за час");
    }

    @Test
    public void createOrderViaHeaderButtonSecondData() {
        mainPage.clickHeaderOrderButton();
        fillOrderFormWithValidDataSecondData();
        orderPage.clickOrderButton();
        orderPage.clickYesInModal();
        assertTrue(orderPage.isOrderSuccessModalDisplayed(),
                "Не отобразилось подтверждение успешного заказа");
    }

    @Test
    public void createOrderViaFooterButtonSecondData() {
        mainPage.scrollToFooterOrderButton();
        mainPage.clickFooterOrderButton();
        fillOrderFormWithValidDataSecondData();
        orderPage.clickOrderButton();
        orderPage.clickYesInModal();
        assertTrue(orderPage.isOrderSuccessModalDisplayed());
    }

    private void fillOrderFormWithValidDataSecondData() {
        orderPage.setCustomerData("Картонов", "Картон", "Картоново д3");
        orderPage.setMetroStation("Черкизовская");
        orderPage.setContactData("89333757483");
        orderPage.clickFurtherButton();
        orderPage.setRentalData("12.09.2026", "сутки", "grey", "Можешь не приходить");
    }
}