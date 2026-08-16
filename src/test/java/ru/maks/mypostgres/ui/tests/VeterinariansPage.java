package ru.maks.mypostgres.ui.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class VeterinariansPage {
    WebDriver webDriver;

    By table = By.xpath("//table[@id='vets']");
    By page2Button = By.xpath("//a[@href='/vets.html?page=2']");
    By page1Button = By.xpath("//a[@href='/vets.html?page=1']");

    public VeterinariansPage(WebDriver webDriver){
        this.webDriver = webDriver;
    }

    public void isDisplayedTable(){
        WebElement webElement = webDriver.findElement(table);
        webElement.isDisplayed();
    }
    public void page2Click(){
        WebElement webElement = webDriver.findElement(page2Button);
        webElement.click();
    }
    public void page1Click(){
        WebElement webElement = webDriver.findElement(page1Button);
        webElement.click();
    }
}
