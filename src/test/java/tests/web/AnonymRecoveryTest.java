//AnonymRecoveryTest
package tests.web;

import core.base.BaseTest;
import core.pages.web.AnonymRecoveryPage;
import core.pages.web.LoginPage;
import core.pages.web.RecoveryByEmailPage;
import core.pages.web.RecoveryByPhonePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AnonymRecoveryTest extends BaseTest {

    private static LoginPage loginPage;
    private static AnonymRecoveryPage anonymRecoveryPage;
    private static RecoveryByPhonePage mobRecoveryByPhonePage;
    private static RecoveryByEmailPage recoveryByEmailPage;

    @BeforeEach
    public void prepare(){
        open(baseUrl);
        loginPage = new LoginPage();
    }

    @Test
    @DisplayName("восстановление логина и пароля")
    public void anonymRecoveryTest(){
        // Попытка входа с некорректными даннами
        loginPage.login("incorrectUser","incorrectPassword");

        for (int i= 0; i < 2; i++){
            loginPage.setPassword("1");
        }

        loginPage.goToRecovery();
        anonymRecoveryPage= new AnonymRecoveryPage();
    }


    @Test
    @DisplayName("восстановление логина и пароля по номеру телефона")
    public void recoveryByPhoneTest(){

        // Попытка входа с некорректными даннами
        loginPage.login("incorrectUser","incorrectPassword");

        for (int i= 0; i < 2; i++){
            loginPage.setPassword("1");
        }

        loginPage.goToRecovery();
        anonymRecoveryPage= new AnonymRecoveryPage();
        anonymRecoveryPage.goToRecoveryByPhone();

        mobRecoveryByPhonePage = new RecoveryByPhonePage();

        String countryCode= mobRecoveryByPhonePage.selectCountryByName("Алжир");
        String expectCountrycode="+213";
        assertEquals(expectCountrycode,countryCode,"код страны не совпадает с ожидаемым");

        //recoveryByPhone.enterPhoneNumber("929");

        mobRecoveryByPhonePage.clickGetCodeByPhone();
        String expectErrortext = "Неправильный номер телефона.";
        mobRecoveryByPhonePage.isErrorMassageTelePhoneVisible();
        String actualErrorMessage= mobRecoveryByPhonePage.getErrorMassageCodeSMS();
        assertEquals(expectErrortext,actualErrorMessage,"сообщение не совпадает об ошибке номера телефона");

    }

    @Test
    @DisplayName("восстановление логина и пароля по почте email")
    public void recoveryByEmailTest() {
// Попытка входа с некорректными даннами
        loginPage.login("incorrectUser", "incorrectPassword");

        for (int i = 0; i < 2; i++) {
            loginPage.setPassword("1");
        }

        loginPage.goToRecovery();
        anonymRecoveryPage = new AnonymRecoveryPage();
        anonymRecoveryPage.goToRecoveryByEmail();

        recoveryByEmailPage = new RecoveryByEmailPage();
        recoveryByEmailPage.enterEmail("test");
        recoveryByEmailPage.clickButtonGetCodeByEmail();
        recoveryByEmailPage.isErrorMassageEmailVisible();
        String expectErrortext="Неправильный формат почты";
        String actualErrorMessage= recoveryByEmailPage.getErrorMassageEmail();
        assertEquals(expectErrortext,actualErrorMessage,"текст ошибки не совпадает");
    }
}
