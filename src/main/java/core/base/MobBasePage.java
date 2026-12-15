package core.base;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public abstract class  MobBasePage {
    // Примеры общих элементов, которые могут использоваться на разных страницах
    protected SelenideElement headerLogo= $("a[tsid='toolbar_logo']");
    protected SelenideElement burger1= $("span[name='24/ico_menu_24']");


    @Step("кликаем на бургер ")
    public void  search1 (String query){
        burger1.shouldBe(visible).click();

    }

    @Step("Кликаем на логотип ОК")
    public  void clickLogo(){
        headerLogo.shouldBe(visible).click();
    }
    // другие общие методы, например, для загрузки страницы, аворизации и т.д.
}
