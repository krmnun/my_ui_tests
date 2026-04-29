package ru.services.practicum.yandex.qa.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import io.qameta.allure.Step;

public abstract class BasePage {

    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

    @Step("Клик по элементу")
    protected void click(Locator locator) {
        locator.click();
    }

    @Step("Заполнение поля значением: {value}")
    protected void fill(Locator locator, String value) {
        locator.fill(value);
    }

    @Step("Получение текста элемента")
    protected String getText(Locator locator) {
        return locator.textContent();
    }

    @Step("Ожидание видимости элемента")
    protected void waitForVisible(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    }
}
