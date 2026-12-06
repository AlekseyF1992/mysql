package ru.netology.web.page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class DashBoardPage {
    private final SelenideElement header = $("[data-test-id=dashboard]");

    // Проверяем загрузку старницы по тексту
    public DashBoardPage() {
        header.shouldBe(visible).shouldHave(text("Личный кабинет"));
    }
}