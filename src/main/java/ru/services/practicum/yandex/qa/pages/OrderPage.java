package ru.services.practicum.yandex.qa.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class OrderPage extends BasePage {

    private final Locator firstNameField = page.getByPlaceholder("* Имя");
    private final Locator lastNameField = page.getByPlaceholder("* Фамилия");
    private final Locator addressField = page.getByPlaceholder("* Адрес: куда привезти заказ");
    private final Locator metroField = page.getByPlaceholder("* Станция метро");
    private final Locator phoneField = page.getByPlaceholder("* Телефон: на него позвонит курьер");
    private final Locator nextButton = page.getByRole(AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Далее"));

    private final Locator dateField = page.getByPlaceholder("* Когда привезти самокат");
    private final Locator rentalPeriodDropdown = page.getByText("* Срок аренды");
    private final Locator commentField = page.getByPlaceholder("Комментарий для курьера");
    private final Locator orderButtonStep2 = page.locator(
            "//div[contains(@class,'Order_Buttons')]//button[text()='Заказать']");

    private final Locator confirmYesButton = page.getByRole(AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Да"));
    private final Locator viewStatusButton = page.getByRole(AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Посмотреть статус"));
    private final Locator successMessage = page.getByText("Заказ оформлен");
    private final Locator modalHeader = page.locator("//div[contains(@class,'Order_ModalHeader')]").last();

    private final Locator nameError = page.getByText("Введите корректное имя");
    private final Locator lastNameError = page.getByText("Введите корректную фамилию");
    private final Locator metroError = page.getByText("Выберите станцию");
    private final Locator phoneError = page.getByText("Введите корректный номер");

    private final Locator step2Title = page.getByText("Про аренду");

    public OrderPage(Page page) {
        super(page);
    }

    // --- Шаг 1 ---

    @Step("Заполнить имя: {firstName}")
    public OrderPage fillFirstName(String firstName) {
        fill(firstNameField, firstName);
        return this;
    }

    @Step("Заполнить фамилию: {lastName}")
    public OrderPage fillLastName(String lastName) {
        fill(lastNameField, lastName);
        return this;
    }

    @Step("Заполнить адрес: {address}")
    public OrderPage fillAddress(String address) {
        fill(addressField, address);
        return this;
    }

    @Step("Выбрать станцию метро: {stationName}")
    public OrderPage selectMetroStation(String stationName) {
        metroField.fill(stationName);
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(stationName)).click();
        return this;
    }

    @Step("Заполнить телефон: {phone}")
    public OrderPage fillPhone(String phone) {
        fill(phoneField, phone);
        return this;
    }

    @Step("Нажать «Далее»")
    public OrderPage clickNext() {
        click(nextButton);
        return this;
    }

    // --- Шаг 2 ---

    @Step("Выбрать дату доставки: {date}")
    public OrderPage fillDeliveryDate(LocalDate date) {
        String dateStr = date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
        dateField.fill(dateStr);
        dateField.press("Enter");
        return this;
    }

    @Step("Выбрать срок аренды: {period}")
    public OrderPage selectRentalPeriod(String period) {
        click(rentalPeriodDropdown);
        page.getByRole(AriaRole.OPTION,
                new Page.GetByRoleOptions().setName(period)).click();
        return this;
    }

    @Step("Выбрать цвет самоката: {color}")
    public OrderPage selectColor(String color) {
        page.getByRole(AriaRole.CHECKBOX,
                new Page.GetByRoleOptions().setName(color)).click();
        return this;
    }

    @Step("Заполнить комментарий: {comment}")
    public OrderPage fillComment(String comment) {
        fill(commentField, comment);
        return this;
    }

    @Step("Нажать «Заказать» на шаге 2")
    public OrderPage clickOrder() {
        click(orderButtonStep2);
        return this;
    }

    @Step("Подтвердить заказ (кнопка «Да»)")
    public OrderPage confirmOrder() {
        waitForVisible(confirmYesButton);
        click(confirmYesButton);
        return this;
    }

    @Step("Получить сообщение об успешном заказе")
    public String getSuccessMessage() {
        waitForVisible(successMessage);
        return getText(successMessage);
    }

    @Step("Получить номер заказа")
    public String getOrderNumber() {
        waitForVisible(modalHeader);
        return getText(modalHeader);
    }

    @Step("Нажать «Посмотреть статус»")
    public OrderStatusPage clickViewStatus() {
        waitForVisible(viewStatusButton);
        click(viewStatusButton);
        return new OrderStatusPage(page);
    }

    // --- Валидация ---

    public String getNameErrorText() {
        waitForVisible(nameError);
        return getText(nameError);
    }

    public String getLastNameErrorText() {
        waitForVisible(lastNameError);
        return getText(lastNameError);
    }

    public String getMetroErrorText() {
        waitForVisible(metroError);
        return getText(metroError);
    }

    public String getPhoneErrorText() {
        waitForVisible(phoneError);
        return getText(phoneError);
    }

    public boolean isNameErrorVisible() {
        return nameError.isVisible();
    }

    public boolean isMetroErrorVisible() {
        return metroError.isVisible();
    }

    public boolean isOnStep2() {
        return step2Title.isVisible();
    }
}
