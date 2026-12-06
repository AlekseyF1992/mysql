package ru.netology.web.page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {
    private final SelenideElement codeField = $("[data-test-id=code] input");
    private final SelenideElement continueButton = $("button");

    public VerificationPage() {
        codeField.shouldBe(visible);
    }

    // ввод кода из БД
    public DashBoardPage validVerification(String code) {
        codeField.setValue(code);
        continueButton.click();
        return new DashBoardPage();
    }
}