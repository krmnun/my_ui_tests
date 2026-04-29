package ru.services.practicum.yandex.qa.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.services.practicum.yandex.qa.BaseUiTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Яндекс Самокат")
@Feature("Навигация")
@Story("Логотип Самоката")
public class LogoTest extends BaseUiTest {

    @Test
    @DisplayName("Клик по логотипу «Самокат» ведёт на главную страницу")
    void clickScooterLogoReturnsToMainPage() {
        mainPage.clickTopOrderButton();
        mainPage.clickScooterLogo();

        assertTrue(mainPage.isOnMainPage(),
                "После клика по логотипу Самоката должны быть на главной странице");
    }
}
