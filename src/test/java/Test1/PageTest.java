package Test1;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.junit.jupiter.api.Assertions.*;

public class PageTest {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = DriverManager.getDriverFirefox();
        driver.get(Constants.BASE_URL);
        DriverManager.closeCookieBanner(driver);
    }

    @AfterEach
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Test
    public void displayCorrectAnswers_whenClickingQuestions() {
        for (int i = 0; i < Constants.EXPECTED_ANSWERS.size(); i++) {
            testQuestionAnswer(i + 1, Constants.EXPECTED_ANSWERS.get(i));
        }
    }

    @Test
    public void closePreviousAnswer_whenOpeningNewQuestion() {
        for (int i = 1; i <= Constants.EXPECTED_ANSWERS.size(); i++) {
            int nextQuestionIndex = i % Constants.EXPECTED_ANSWERS.size() + 1;
            testAnswerClosing(i, nextQuestionIndex);
        }
    }

    private void testQuestionAnswer(int questionNumber, String expectedAnswer) {
        WebElement question = getQuestionElement(questionNumber);
        WebElement answer = getAnswerElement(questionNumber);

        assertFalse(answer.isDisplayed(), "Ответ должен быть скрыт до клика на вопрос " + questionNumber);

        question.click();
        waitForVisibility(answer);

        assertEquals(expectedAnswer, answer.getText(),
                "Неверный текст ответа для вопроса " + questionNumber);
    }

    private void testAnswerClosing(int questionNumber, int nextQuestionNumber) {
        WebElement question = getQuestionElement(questionNumber);
        WebElement nextQuestion = getQuestionElement(nextQuestionNumber);
        WebElement answer = getAnswerElement(questionNumber);

        question.click();
        waitForVisibility(answer);

        nextQuestion.click();
        waitForInvisibility(answer);
    }

    private WebElement getQuestionElement(int number) {
        return driver.findElement(By.xpath(
                String.format(Constants.QUESTION_XPATH, number)
        ));
    }

    private WebElement getAnswerElement(int number) {
        return driver.findElement(By.xpath(
                String.format(Constants.ANSWER_XPATH, number)
        ));
    }

    private void waitForVisibility(WebElement element) {
        new WebDriverWait(driver, Constants.WAIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOf(element));
    }

    private void waitForInvisibility(WebElement element) {
        new WebDriverWait(driver, Constants.WAIT_TIMEOUT)
                .until(ExpectedConditions.invisibilityOf(element));
    }
}
