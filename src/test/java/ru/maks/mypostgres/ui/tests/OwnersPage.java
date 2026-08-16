package ru.maks.mypostgres.ui.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OwnersPage {
    WebDriver webDriver;

    By findField = By.xpath("//input[@class='form-control']");
    By findButton = By.xpath("//button[@class='btn btn-primary']");

    public OwnersPage(WebDriver webDriver){
        this.webDriver = webDriver;
    }

    public void findPeople(){
        WebElement webElement = webDriver.findElement(findField);
        webElement.sendKeys("Davis");
    }
    public void findButtonClick(){
        WebElement webElement = webDriver.findElement(findButton);
        webElement.click();
    }
}
