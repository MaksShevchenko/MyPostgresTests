package ru.maks.mypostgres.ui.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.maks.mypostgres.ui.Config;
import ru.maks.mypostgres.ui.Links;

public class VeterinariansTest extends Config {
    VeterinariansPage veterinariansPage;

    @BeforeEach
    @Override
    public void setup(){
        super.setup();
        veterinariansPage = new VeterinariansPage(webDriver);
        openURL(Links.VET_URL);
    }

    @Test
    public void vetPage(){
        //Проверяем отображение на странице ветеринаров(таблицу,кликаем страницы списка)
        veterinariansPage.isDisplayedTable();
        veterinariansPage.page2Click();
        veterinariansPage.page1Click();
    }
}
