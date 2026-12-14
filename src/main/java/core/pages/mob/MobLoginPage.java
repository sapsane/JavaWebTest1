package core.pages.mob;


import com.codeborne.selenide.SelenideElement;
import core.base.MobileBaseTest;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class MobLoginPage extends MobileBaseTest {
    private final String usernameField ="[data-test-id='login-input']";
    private final String passwordField ="[data-test-id='password-input']";
    private final String loginButton ="button[data-test-id='enter-action']";
    private final String forgotPasswordLink="[data-test-id='forgot-password-link']";
    private final String registrationButton="[data-test-id='registration-action']";


    // локаторы для кнопок соц сетей
    private final String vkButton ="[data-l='t,vkc']";
    private final String mailRuButton ="i[role='img'].__mailru";
    private final String yandexButton ="i[role='img'].__yandex";

    //локатор для элемента с сообщением об ошибке входа
    private  final String errorMessage = "span[data-test-id='login-form-error']";

    // Локатор для перехода к восстановлению
    private SelenideElement goToRecoveryButton = $("a[data-test-id='recovery-action']");

    //нажать на кнопку не получается войти
    private SelenideElement iCanNotLogIn = $("button[data-test-id='forgot-password-link']");


    {
        VerifyPageElements();
    }

    @Step("Проверяем видимость всех элементов страницы")
    private void VerifyPageElements() {
        $(usernameField).shouldBe(visible);
        $(passwordField).shouldBe(visible);
        $(loginButton).shouldBe(visible);
        $(forgotPasswordLink).shouldBe(visible);
        $(registrationButton).shouldBe(visible);
        $(vkButton).shouldBe(visible);
        $(mailRuButton).shouldBe(visible);
        $(yandexButton).shouldBe(visible);
        $(iCanNotLogIn).shouldBe(visible);
    }
    @Step("Проверяем видимость сообщения об ошибке входа")
    public boolean isErrorMassageVisible(){

        return $(errorMessage).shouldBe(visible).exists();
    }
    @Step("Получаем текст сообщения об ошибке входа")
    public String getErrorMassageText(){

        return $(errorMessage).shouldBe(visible).getText();
    }

    @Step("Вход на сайт с логином: {username} и {password}")
    public void login(String username, String password){
        $(usernameField).shouldBe(visible).click();
        $(usernameField).shouldBe(visible).setValue(username);
        $(passwordField).shouldBe(visible).click();
        $(passwordField).shouldBe(visible).setValue(password);
        $(loginButton).shouldBe(visible).click();
    }
    @Step("Вход на сайт с логином: {username} и без пароля")
    public void loginWithoutPassword(String username){
        $(usernameField).shouldBe(visible).click();
        $(usernameField).shouldBe(visible).setValue(username);
        $(passwordField).shouldBe(visible).clear();
        $(loginButton).shouldBe(visible).click();
    }
    @Step("Вход на сайт с паролем {password} без логина")
    public void setPassword(String password){
        $(usernameField).shouldBe(visible).clear();
        $(passwordField).shouldBe(visible).click();
        $(passwordField).shouldBe(visible).setValue(password);
        $(loginButton).shouldBe(visible).click();
    }

    @Step("Кликаем на кнопку Войти")
    public void clickLogin() {
        $(loginButton).shouldBe(visible).click();
    }

    @Step("Переходим на страницу восстановления пароля")
    public void openForgotPasswordPage(){
        $(forgotPasswordLink).shouldBe(visible).click();
    }

    @Step("Преходим на страницу регистрации")
    public void openRegistrationPage() {
        $(registrationButton).shouldBe(visible).click();
    }

    //Методы для перехода на страницы авторизации через соцсети
    @Step("Входим на сайт через ВКонтакте")
    public void loginWithVK(){

        $(vkButton).shouldBe(visible).click();
    }

    @Step("Входим на сайт через mail.ru")
    public void loginWithMailRu(){
        $(mailRuButton).shouldBe(visible).click();
    }

    @Step("Входим на сайт через Yandex")
    public void loginWithYandex(){
        $(yandexButton).shouldBe(visible).click();
    }

    @Step("Нажимаем восстановить профиль")
    public void goToRecovery(){
        goToRecoveryButton.shouldBe(visible).click();
    }
    @Step("нажать 'не получается войти'")
    public void iCanNotLogIn2(){
        iCanNotLogIn.shouldBe(visible).click();
    }

}
