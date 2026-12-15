package tests.mob;

import core.base.BaseTest;
import core.base.MobileBaseTest;
import core.pages.mob.MobLoginPage;
import core.pages.web.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MobLoginWithWrongCredentialsTest extends MobileBaseTest {

    private static MobLoginPage mobLoginPage;

    @BeforeEach
    public void prepare(){
        open(baseUrl);
        mobLoginPage = new MobLoginPage();
    }

    @Test
    @DisplayName("невеные логин и пароль")
    public void loginWithWrongCredentials() {
        // попытка входа с не корректными данными
        mobLoginPage.login("incorrectUser","incorrectPassword");
        //$("[data-test-id='not-robot-captcha-checkbox']").click();

        // проверка наличия сообщения об ошибке
        assertTrue(mobLoginPage.isErrorMassageVisible(),"Сообщение об ошибке не отображается");

        // проверка текста сообщения об ошибке
        String expectedErrorMassage = "Неправильно указан логин и/или пароль";
        String actualErrorMessage= mobLoginPage.getErrorMassageText();
        assertEquals(expectedErrorMassage, actualErrorMessage,"Текст сообщения об ошибке не совпадает");
    }

    @Test
    @DisplayName("Логин без пароля")
    public void loginWithOutPassword(){
        mobLoginPage.loginWithoutPassword("incorrectUser");

        // проверка наличия сообщения об ошибке
        assertTrue(mobLoginPage.isErrorMassageVisible(),"Сообщение об ошибке не отображается");

        // проверка текста сообщения об ошибке
        String expectedErrorMassage = "Введите пароль";
        String actualErrorMessage= mobLoginPage.getErrorMassageText();
        assertEquals(expectedErrorMassage, actualErrorMessage,"Текст сообщения об ошибке не совпадает");
    }

    @Test
    @DisplayName("Пароль без логина")
    public void passwordWithOutLogin() {
        mobLoginPage.setPassword("incorrectPassword");

        // проверка наличия сообщения об ошибке
        assertTrue(mobLoginPage.isErrorMassageVisible(), "Сообщение об ошибке не отображается");

        String expectedErrorMassage = "Введите логин";
        String actualErrorMessage = mobLoginPage.getErrorMassageText();
        assertEquals(expectedErrorMassage, actualErrorMessage, "Текст сообщения об ошибке не совпадает");
    }
}
