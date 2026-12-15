package tests.mob;

import core.base.BaseTest;
import core.base.MobileBaseTest;
import core.pages.mob.MobAnonymRecoveryPage;
import core.pages.mob.MobLoginPage;
import core.pages.web.AnonymRecoveryPage;
import core.pages.web.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MobGoToCustomerSupportTest extends MobileBaseTest {

    private static MobLoginPage mobLoginPage;
    private static MobAnonymRecoveryPage mobAnonymRecoveryPage;

    @BeforeEach
    public void prepare(){
        open(baseUrl);
        mobLoginPage = new MobLoginPage();
    }

    @Test
    @DisplayName("Переход к службе поддержки")
    public void goToCustomerSupport() {
        mobLoginPage.iCanNotLogIn2();
        mobAnonymRecoveryPage= new MobAnonymRecoveryPage();
        mobAnonymRecoveryPage.goToSupport();
        boolean openChatWindow = mobAnonymRecoveryPage.setOpenChatWindow();
        assertTrue(openChatWindow,"открытие чата с поддержкой не произошло");
        mobAnonymRecoveryPage.setCloseSupportChat();
        mobAnonymRecoveryPage.confirmCloseChatSupport();
        boolean openChatWindow2 = mobAnonymRecoveryPage.setCloseChatWindow();
        assertFalse(openChatWindow2,"закрытие чата с поддержкой не произошло");
    }









}
