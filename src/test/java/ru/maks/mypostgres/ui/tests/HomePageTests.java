package ru.maks.mypostgres.ui.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.maks.mypostgres.ui.Config;
import ru.maks.mypostgres.ui.Links;

public class HomePageTests extends Config {
    HomePage homePage;

    @BeforeEach
    @Override
    public void setup(){
        super.setup();
        homePage = new HomePage(webDriver);
        openURL(Links.BASE_URL);
    }

    @Test
    public void brandButtonTest(){
        //Проверяем отображение брэнда и клик
        homePage.isDisplayedBrandTitle();
        //Проверяем наличие картинки на гл странице
        homePage.isDisplayedImage();
        //Проверяем кнопку FindOwners, отображение и клик
        homePage.findOwnersButton();
        //Проверяем кнопку Veterinarians, отображение и клик
        homePage.veterinariansButton();
        //Проверяем кнопку Error, отображение и клик
        homePage.errorButton();
    }


}
