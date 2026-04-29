package ru.services.practicum.yandex.qa.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.services.practicum.yandex.qa.pages.OrderPage;
import ru.services.practicum.yandex.qa.pages.OrderStatusPage;
import ru.services.practicum.yandex.qa.BaseUiTest;
import ru.services.practicum.yandex.qa.utils.DataGenerator;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Яндекс Самокат")
@Feature("Заказ самоката")
@Story("Проверка статуса заказа")
public class OrderStatusTest extends BaseUiTest {

    @Test
    @DisplayName("Создать заказ → посмотреть статус заказа")
    void createOrderAndCheckStatus() {
        OrderPage orderPage = mainPage.clickTopOrderButton();

        orderPage
                .fillFirstName(DataGenerator.generateFirstName())
                .fillLastName(DataGenerator.generateLastName())
                .fillAddress(DataGenerator.generateAddress())
                .selectMetroStation(DataGenerator.getRandomMetroStation())
                .fillPhone(DataGenerator.generatePhone())
                .clickNext()
                .fillDeliveryDate(LocalDate.now().plusDays(1))
                .selectRentalPeriod("сутки")
                .selectColor("чёрный жемчуг")
                .fillComment(DataGenerator.generateComment())
                .clickOrder()
                .confirmOrder();

        assertTrue(orderPage.getSuccessMessage().contains("Заказ оформлен"),
                "Заказ должен быть оформлен");

        assertNotNull(orderPage.getOrderNumber(),
                "Номер заказа не должен быть null");

        OrderStatusPage statusPage = orderPage.clickViewStatus();
        assertTrue(statusPage.isPageLoaded(),
                "Страница статуса заказа должна загрузиться");
        assertTrue(statusPage.isOrderDetailsVisible(),
                "Детали заказа должны быть видны на странице статуса");
    }
}
