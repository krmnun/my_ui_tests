package ru.services.practicum.yandex.qa;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import ru.services.practicum.yandex.qa.pages.MainPage;

public abstract class BaseUiTest {

    protected static final String BASE_URL = "https://qa-scooter.praktikum-services.ru/";

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    protected MainPage mainPage;

    @BeforeEach
    void setUp() {
        playwright = Playwright.create();
        browser = playwright.firefox().launch(
                new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();

        Allure.step("Открыть главную страницу", () -> page.navigate(BASE_URL));

        Allure.step("Принять cookies", () ->
                page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("да все привыкли")).click());

        mainPage = new MainPage(page);
    }

    @AfterEach
    void tearDown() {
        if (page != null) page.close();
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
