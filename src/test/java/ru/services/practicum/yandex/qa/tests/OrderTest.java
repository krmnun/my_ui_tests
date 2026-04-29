package ru.services.practicum.yandex.qa.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.services.practicum.yandex.qa.pages.OrderPage;
import ru.services.practicum.yandex.qa.BaseUiTest;
import ru.services.practicum.yandex.qa.utils.DataGenerator;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Яндекс Самокат")
@Feature("Заказ самоката")
@Story("Позитивный сценарий")
public class OrderTest extends BaseUiTest {

    @Test
    @DisplayName("Заказ через верхнюю кнопку «Заказать»")
    void orderViaTopButton() {
        OrderPage orderPage = mainPage.clickTopOrderButton();
        fillAndConfirmOrder(orderPage);

        String msg = orderPage.getSuccessMessage();
        assertTrue(msg.contains("Заказ оформлен"),
                "Должно появиться сообщение об успешном заказе");
    }

    @Test
    @DisplayName("Заказ через нижнюю кнопку «Заказать»")
    void orderViaBottomButton() {
        OrderPage orderPage = mainPage.clickBottomOrderButton();
        fillAndConfirmOrder(orderPage);

        String msg = orderPage.getSuccessMessage();
        assertTrue(msg.contains("Заказ оформлен"),
                "Должно появиться сообщение об успешном заказе");
    }

    private void fillAndConfirmOrder(OrderPage orderPage) {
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
    }
}
