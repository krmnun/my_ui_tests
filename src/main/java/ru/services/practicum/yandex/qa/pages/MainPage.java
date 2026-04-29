package ru.services.practicum.yandex.qa.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

public class MainPage extends BasePage {

    private static final String BASE_URL = "https://qa-scooter.praktikum-services.ru/";

    private final Locator topOrderButton = page.getByRole(AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Заказать").setExact(true)).first();
    private final Locator bottomOrderButton = page.locator(
            "//button[contains(@class,'Button_Button') and text()='Заказать']").last();
    private final Locator scooterLogo = page.getByRole(AriaRole.LINK,
            new Page.GetByRoleOptions().setName("Scooter"));

    private static final String[] FAQ_QUESTIONS = {
            "Сколько это стоит? И как оплатить?",
            "Хочу сразу несколько самокатов! Так можно?",
            "Как рассчитывается время аренды?",
            "Можно ли заказать самокат прямо на сегодня?",
            "Можно ли продлить заказ или вернуть самокат раньше?",
            "Вы привозите зарядку вместе с самокатом?",
            "Можно ли отменить заказ?",
            "Я жизу за МКАДом, привезёте?"
    };

    private static final String[] FAQ_ANSWERS = {
            "Сутки — 400 рублей. Оплата курьеру — наличными или картой.",
            "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.",
            "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.",
            "Только начиная с завтрашнего дня. Но скоро станем расторопнее.",
            "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.",
            "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.",
            "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.",
            "Да, обязательно. Всем самокатов! И Москве, и Московской области."
    };

    public MainPage(Page page) {
        super(page);
    }

    public static String[] getFaqQuestions() {
        return FAQ_QUESTIONS;
    }

    public static String[] getFaqAnswers() {
        return FAQ_ANSWERS;
    }

    @Step("Клик по верхней кнопке «Заказать»")
    public OrderPage clickTopOrderButton() {
        click(topOrderButton);
        return new OrderPage(page);
    }

    @Step("Клик по нижней кнопке «Заказать»")
    public OrderPage clickBottomOrderButton() {
        click(bottomOrderButton);
        return new OrderPage(page);
    }

    @Step("Клик по вопросу FAQ #{index}")
    public MainPage clickFaqQuestion(int index) {
        Locator question = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(FAQ_QUESTIONS[index]));
        click(question);
        return this;
    }

    @Step("Получить текст ответа FAQ #{index}")
    public String getFaqAnswer(int index) {
        Locator answer = page.getByRole(AriaRole.REGION,
                new Page.GetByRoleOptions().setName(FAQ_QUESTIONS[index]));
        waitForVisible(answer);
        return getText(answer);
    }

    @Step("Клик по логотипу «Самокат»")
    public MainPage clickScooterLogo() {
        click(scooterLogo);
        return this;
    }

    @Step("Проверка: находимся на главной странице")
    public boolean isOnMainPage() {
        String url = page.url();
        return url.equals(BASE_URL) || url.equals(BASE_URL.substring(0, BASE_URL.length() - 1));
    }
}
