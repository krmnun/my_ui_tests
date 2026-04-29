package ru.services.practicum.yandex.qa.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ru.services.practicum.yandex.qa.pages.MainPage;
import ru.services.practicum.yandex.qa.BaseUiTest;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Яндекс Самокат")
@Feature("Главная страница")
@Story("Вопросы о важном")
public class FaqTest extends BaseUiTest {

    static Stream<Arguments> faqDataProvider() {
        String[] questions = MainPage.getFaqQuestions();
        String[] answers = MainPage.getFaqAnswers();
        Stream.Builder<Arguments> builder = Stream.builder();
        for (int i = 0; i < questions.length; i++) {
            builder.add(Arguments.of(i, questions[i], answers[i]));
        }
        return builder.build();
    }

    @ParameterizedTest(name = "Вопрос #{0}: {1}")
    @MethodSource("faqDataProvider")
    @DisplayName("При клике на вопрос открывается корректный ответ")
    void clickFaqQuestionShouldShowCorrectAnswer(int index, String question, String expectedAnswer) {
        String actualAnswer = mainPage
                .clickFaqQuestion(index)
                .getFaqAnswer(index);

        assertTrue(actualAnswer.contains(expectedAnswer),
                "Ответ на вопрос \"" + question + "\" должен содержать: " + expectedAnswer);
    }
}
