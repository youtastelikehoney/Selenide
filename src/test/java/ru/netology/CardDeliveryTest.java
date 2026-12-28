package ru.netology;


import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selectors;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CardDeliveryTest {

    public String generateDate (int days, String pattern) {
    return LocalDate.now().plusDays(days).format(DateTimeFormatter.ofPattern(pattern));

    }

    @Test
    void shouldBookDeliveryCard () {

        Selenide.open("http://localhost:9999/");

        String planningDate = generateDate(4,"dd.MM.yyyy");

        $("[data-test-id='city'] input").setValue("Калининград").pressEnter();
        $("[data-test-id='date'] input").click();
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE).setValue(planningDate).pressEnter();
        $("[data-test-id='name'] input").setValue("Дьякова Анастасия");
        $("[data-test-id='phone'] input").setValue("+79531452345");
        $("[data-test-id='agreement']").click();
        $(Selectors.withText("Забронировать")).click();

    $(Selectors.withText("Успешно!")).should(Condition.visible, Duration.ofSeconds(15));

    }

}
