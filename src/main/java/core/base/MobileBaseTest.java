package core.base;

import org.openqa.selenium.chrome.ChromeOptions;
import com.codeborne.selenide.Configuration;

import java.util.Map;


public class MobileBaseTest extends AbstractBaseTest {

    @Override
    protected void configure() {
        Configuration.browser = "chrome";

        //настройка эмуляции мобильного устройства
        ChromeOptions chromeOptions= new ChromeOptions();

        // Имя устройства - любое из списка DevTools (Toggle Device Toolbar): iPhone X, iPhone XR ...
        chromeOptions.setExperimentalOption("mobileEmulation",
                Map.of("deviceName","iPhone XR")  //указываем устройство
        );

        //Применяем настройки ChromeOptions
     Configuration.browserCapabilities = chromeOptions;
    }
}
