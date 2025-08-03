package Test1;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class Constants {
    public static final Duration WAIT_TIMEOUT = Duration.ofSeconds(5);
    public static final String BASE_URL = "https://qa-scooter.praktikum-services.ru/";
    public static final String COOKIE_BANNER_BUTTON_CLASS = "App_CookieButton__3cvqF"; // Локатор для банера куки

    public static final List<String> EXPECTED_ANSWERS = Arrays.asList(
            "Сутки — 400 рублей. Оплата курьеру — наличными или картой.",
            "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.",
            "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.",
            "Только начиная с завтрашнего дня. Но скоро станем расторопнее.",
            "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.",
            "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.",
            "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.",
            "Да, обязательно. Всем самокатов! И Москве, и Московской области."
    );

    public static final String QUESTION_XPATH = "//div[@class='accordion__item'][%d]//div[@class='accordion__button']"; // Локатор для поиска вопроса
    public static final String ANSWER_XPATH = "//div[@class='accordion__item'][%d]//div[@class='accordion__panel']/p"; // Локатор для поиска текста
}

