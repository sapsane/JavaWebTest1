package core.pages.mob;

import com.codeborne.selenide.SelenideElement;
import core.base.BasePage;
import core.base.MobBasePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class MobAnonymRecoveryPage extends MobBasePage {
    private final String  recoveryByPhoneButton = "a[data-l='t,phone']";
    private final String recoveryByEmailButton = "a[data-l='t,email']";
    private final String goToSupportButton = "a[data-l='t,support']";
    private final String closeSupportChat = "span[data-icon-name='ico_close_16']";
    private final String confirmChatClosure = "//button[.//text()='Да']";
    private final String openChatWindow = "div.support_chat_user-name";
    {
        VerifyPageElements();
    }
    @Step("Проверяем видимость всех элементов страницы")
    private void VerifyPageElements() {
        $(recoveryByPhoneButton).shouldBe(visible);
        $(recoveryByEmailButton).shouldBe(visible);
        $(goToSupportButton).shouldBe(visible);
    }
    @Step("нажимаем на кнопку восстановления через телефон")
    public void goToRecoveryByPhone() {
        $(recoveryByPhoneButton).shouldBe(visible).click();
    }

    @Step("Нажимаем на кнопку восстановления через почту")
    public void goToRecoveryByEmail(){
        $(recoveryByEmailButton).shouldBe(visible).click();
    }

    @Step("Переходим к технической поддержке")
    public void goToSupport(){
        $(goToSupportButton).shouldBe(visible).click();
    }

    @Step("Закрыть чат с поддержкой")
    public void setCloseSupportChat(){
        $(closeSupportChat).shouldBe(visible).click();
    }

    @Step("Подтверждение закрытия чата с поддержкой")
    public void confirmCloseChatSupport(){

        $x(confirmChatClosure).shouldBe(visible).click();
    }
    @Step("открытие окна чата с поддержкой")
    public boolean setOpenChatWindow() {
        return $(openChatWindow).shouldBe(visible).exists();
    }

    @Step("закрытие окна чата с поддержкой")
    public boolean setCloseChatWindow(){
        return $(openChatWindow).shouldNotBe(visible).exists();
    }
}
