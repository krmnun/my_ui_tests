package ru.services.practicum.yandex.qa.pages;

import com.microsoft.playwright.Page;

public class OrderStatusPage extends BasePage {

    public OrderStatusPage(Page page) {
        super(page);
    }

    public boolean isPageLoaded() {
        return page.url().contains("/track");
    }

    public boolean isOrderDetailsVisible() {
        return isPageLoaded() && page.content().length() > 100;
    }
}
