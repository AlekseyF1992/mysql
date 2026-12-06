package ru.netology.web.page;

import com.codeborne.selenide.SelenideElement;
import ru.netology.web.data.DataHelper.AuthInfo;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {
    private final SelenideElement loginField = $("[data-test-id=login] input");
    private final SelenideElement passwordField = $("[data-test-id=password] input");
    private final SelenideElement loginButton = $("[data-test-id=action-login]");

    public LoginPage() {
        loginField.shouldBe(visible);
    }

    // открываем страницу верификации
    public VerificationPage validLogin(AuthInfo info) {
        fillAndSubmit(info);
        return new VerificationPage();
    }

    public LoginPage invalidLogin(AuthInfo info) {
        fillAndSubmit(info);
        return new LoginPage();
    }

    private void fillAndSubmit(AuthInfo info) {
        loginField.setValue(info.getLogin());
        passwordField.setValue(info.getPassword());
        loginButton.click();
    }
}