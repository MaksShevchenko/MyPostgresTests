package ru.maks.mypostgres.ui.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.maks.mypostgres.ui.Config;
import ru.maks.mypostgres.ui.Links;

public class OwnersPageTest extends Config {
    OwnersPage ownersPage;

    @BeforeEach
    @Override
    public void setup(){
        super.setup();
        ownersPage = new OwnersPage(webDriver);
        openURL(Links.OWNERS_URL);
    }

    @Test
    public void findPeopleTest(){
        ownersPage.findPeople();
        ownersPage.findButtonClick();
    }

}
