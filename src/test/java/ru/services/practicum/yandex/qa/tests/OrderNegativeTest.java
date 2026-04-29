package ru.services.practicum.yandex.qa.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ru.services.practicum.yandex.qa.pages.OrderPage;
import ru.services.practicum.yandex.qa.BaseUiTest;
import ru.services.practicum.yandex.qa.utils.DataGenerator;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Яндекс Самокат")
@Feature("Заказ самоката")
@Story("Негативные проверки")
public class OrderNegativeTest extends BaseUiTest {

    @Test
    @DisplayName("Цифры в поле «Имя» — заказ не создаётся")
    void invalidNameWithDigitsShouldShowError() {
        OrderPage orderPage = mainPage.clickTopOrderButton();

        orderPage
                .fillFirstName(DataGenerator.generateInvalidName())
                .fillLastName(DataGenerator.generateLastName())
                .fillAddress(DataGenerator.generateAddress())
                .selectMetroStation(DataGenerator.getRandomMetroStation())
                .fillPhone(DataGenerator.generatePhone())
                .clickNext();

        assertTrue(orderPage.isNameErrorVisible(),
                "Должна отображаться ошибка «Введите корректное имя»");
        assertFalse(orderPage.isOnStep2(),
                "Не должны перейти на шаг 2 при невалидном имени");
    }

    static Stream<Arguments> validationErrorProvider() {
        return Stream.of(
                Arguments.of("Пустое имя", "name", "Введите корректное имя"),
                Arguments.of("Пустая фамилия", "lastName", "Введите корректную фамилию"),
                Arguments.of("Пустой телефон", "phone", "Введите корректный номер")
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("validationErrorProvider")
    @DisplayName("Ошибки валидации для полей формы")
    void emptyFieldsShouldShowValidationErrors(String testName, String fieldType, String expectedError) {
        OrderPage orderPage = mainPage.clickTopOrderButton();

        fillAllValidFields(orderPage);
        clearField(orderPage, fieldType);
        orderPage.clickNext();

        String actualError = getErrorText(orderPage, fieldType);
        assertTrue(actualError.contains(expectedError),
                "Ошибка должна содержать: " + expectedError + ", но получили: " + actualError);
    }

    @Test
    @DisplayName("Не выбрана станция метро — ошибка")
    void emptyMetroShouldShowError() {
        OrderPage orderPage = mainPage.clickTopOrderButton();

        orderPage.fillFirstName(DataGenerator.generateFirstName())
                .fillLastName(DataGenerator.generateLastName())
                .fillAddress(DataGenerator.generateAddress())
                .fillPhone(DataGenerator.generatePhone())
                .clickNext();

        assertTrue(orderPage.isMetroErrorVisible(),
                "Должна отображаться ошибка «Выберите станцию»");
    }

    private void fillAllValidFields(OrderPage orderPage) {
        orderPage.fillFirstName(DataGenerator.generateFirstName())
                .fillLastName(DataGenerator.generateLastName())
                .fillAddress(DataGenerator.generateAddress())
                .selectMetroStation(DataGenerator.getRandomMetroStation())
                .fillPhone(DataGenerator.generatePhone());
    }

    private void clearField(OrderPage orderPage, String fieldType) {
        switch (fieldType) {
            case "name" -> orderPage.fillFirstName("");
            case "lastName" -> orderPage.fillLastName("");
            case "phone" -> orderPage.fillPhone("");
        }
    }

    private String getErrorText(OrderPage orderPage, String fieldType) {
        return switch (fieldType) {
            case "name" -> orderPage.getNameErrorText();
            case "lastName" -> orderPage.getLastNameErrorText();
            case "phone" -> orderPage.getPhoneErrorText();
            default -> "";
        };
    }
}
