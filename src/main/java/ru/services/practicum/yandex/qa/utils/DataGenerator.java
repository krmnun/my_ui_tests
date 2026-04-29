package ru.services.practicum.yandex.qa.utils;

import com.github.javafaker.Faker;

import java.util.Locale;

public class DataGenerator {

    private static final Faker FAKER = new Faker(new Locale("ru"));

    private DataGenerator() {}

    public static String generateFirstName() {
        return FAKER.name().firstName();
    }

    public static String generateLastName() {
        return FAKER.name().lastName();
    }

    public static String generateAddress() {
        return FAKER.address().streetAddress();
    }

    public static String generatePhone() {
        return "79" + FAKER.number().digits(9);
    }

    public static String generateComment() {
        return FAKER.lorem().sentence(5);
    }

    public static String generateInvalidName() {
        return FAKER.number().digits(7);
    }

    public static String getRandomMetroStation() {
        String[] stations = {
                "Чистые пруды", "Лубянка", "Охотный Ряд", "Кропоткинская",
                "Парк культуры", "Тверская", "Маяковская", "Белорусская"
        };
        return stations[FAKER.random().nextInt(stations.length)];
    }
}
