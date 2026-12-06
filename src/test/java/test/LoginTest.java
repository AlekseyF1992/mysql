package ru.netology.web.test;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.netology.web.data.DataHelper;
import ru.netology.web.db.DbHelper;
import ru.netology.web.page.LoginPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest {

    private final DbHelper db = new DbHelper();

    @BeforeAll
    static void setUp() {
        Configuration.baseUrl = "http://localhost:9999";
        Configuration.browserSize = "1920x1080";
        Configuration.headless = true;
    }

    @Test
    void shouldLoginWithCodeFromDatabase() throws Exception {
        var auth = DataHelper.getAuthInfo();

        // 1. Открываем страницу логина и входим
        LoginPage loginPage = open(Configuration.baseUrl, LoginPage.class);
        var verificationPage = loginPage.validLogin(auth);

        // 2. определяем код из таблицы auth_codes
        String code = db.getVerificationCode(auth.getLogin());

        // 3. Вводим код из БД
        verificationPage.validVerification(code);
    }

    @Test
    void shouldBlockUserAfterThreeWrongPasswords() throws Exception {
        var wrong = DataHelper.getWrongAuthInfo();

        // Три попытки входа с неверным паролем
        LoginPage loginPage = open(Configuration.baseUrl, LoginPage.class);
        for (int i = 0; i < 3; i++) {
            loginPage = loginPage.invalidLogin(wrong);
        }

        // Ожидаем, что после трёх неверных попыток пользователь заблокирован
        assertEquals("blocked", db.getUserStatus(wrong.getLogin()));
    }
}