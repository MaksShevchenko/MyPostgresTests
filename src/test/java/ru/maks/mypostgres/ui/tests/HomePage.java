package ru.maks.mypostgres.ui.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {
    WebDriver webDriver;

    By brandButton = By.xpath("//a[@class='navbar-brand']");
    By image = By.xpath("//img[@class='img-responsive']");
    By findOwnersButton = By.xpath("//span[@class='fa fa-search']");
    By veterinariansButton = By.xpath("//a[@title='veterinarians']");
    By errorButton = By.xpath("//a[@title='trigger a RuntimeException to see how it is handled']");

    public HomePage(WebDriver webDriver){
        this.webDriver= webDriver;
    }

    public void isDisplayedBrandTitle(){
        WebElement webElement = webDriver.findElement(brandButton);
        webElement.isDisplayed();
        webElement.click();
    }
    public void isDisplayedImage(){
        WebElement webElement = webDriver.findElement(image);
        webElement.isDisplayed();
    }
    public void findOwnersButton(){
        WebElement webElement = webDriver.findElement(findOwnersButton);
        webElement.isDisplayed();
        webElement.click();
    }
    public void veterinariansButton(){
        WebElement webElement = webDriver.findElement(veterinariansButton);
        webElement.isDisplayed();
        webElement.click();
    }
    public void errorButton(){
        WebElement webElement = webDriver.findElement(errorButton);
        webElement.isDisplayed();
        webElement.click();
    }
}
