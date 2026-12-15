package tests.mob;

import core.base.BaseTest;
import core.base.MobileBaseTest;
import core.pages.mob.MobAnonymRecoveryPage;
import core.pages.mob.MobLoginPage;
import core.pages.mob.MobRecoveryByEmailPage;
import core.pages.mob.MobRecoveryByPhonePage;
import core.pages.web.AnonymRecoveryPage;
import core.pages.web.LoginPage;
import core.pages.web.RecoveryByEmailPage;
import core.pages.web.RecoveryByPhonePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class MobAnonymRecoveryTest extends MobileBaseTest {

    private static MobLoginPage mobLoginPage;
    private static MobAnonymRecoveryPage mobAnonymRecoveryPage;
    private static MobRecoveryByPhonePage mobRecoveryByPhonePage;
    private static MobRecoveryByEmailPage mobRecoveryByEmailPage;

    @BeforeEach
    public void prepare(){
        open(baseUrl);
        mobLoginPage = new MobLoginPage();
    }
    @Test
    @DisplayName("Мобильный. Восстановление логина и пароля")
    public void anonymRecoveryTest(){
        // Попытка входа с некорректными даннами
        mobLoginPage.login("incorrectUser","incorrectPassword");

        for (int i= 0; i < 2; i++){
            mobLoginPage.setPassword("1");
        }

        mobLoginPage.goToRecovery();
        mobAnonymRecoveryPage= new MobAnonymRecoveryPage();
    }


    @Test
    @DisplayName("Мобильный. Восстановление логина и пароля по номеру телефона")
    public void recoveryByPhoneTest(){

        // Попытка входа с некорректными даннами
        mobLoginPage.login("incorrectUser","incorrectPassword");
        /*
        for (int i= 0; i < 2; i++){
            mobLoginPage.setPassword("1");
        }
        mobLoginPage.goToRecovery();
         */
        mobLoginPage.iCanNotLogIn2();


        mobAnonymRecoveryPage= new MobAnonymRecoveryPage();
        mobAnonymRecoveryPage.goToRecoveryByPhone();

        mobRecoveryByPhonePage = new MobRecoveryByPhonePage();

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
    @DisplayName("Мобильный телефон. Восстановление логина и пароля по почте email")
    public void recoveryByEmailTest() {
// Попытка входа с некорректными даннами
        mobLoginPage.login("incorrectUser", "incorrectPassword");

        /*
        for (int i = 0; i < 2; i++) {
            mobLoginPage.setPassword("1");
        }
        mobLoginPage.goToRecovery();
         */


        mobLoginPage.iCanNotLogIn2();
        mobAnonymRecoveryPage = new MobAnonymRecoveryPage();
        mobAnonymRecoveryPage.goToRecoveryByEmail();

        mobRecoveryByEmailPage = new MobRecoveryByEmailPage();
        mobRecoveryByEmailPage.enterEmail("test");
        mobRecoveryByEmailPage.clickButtonGetCodeByEmail();
        mobRecoveryByEmailPage.isErrorMassageEmailVisible();
        String expectErrortext="Неправильный формат почты";
        String actualErrorMessage= mobRecoveryByEmailPage.getErrorMassageEmail();
        assertEquals(expectErrortext,actualErrorMessage,"текст ошибки не совпадает");
    }

}
