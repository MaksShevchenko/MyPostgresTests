package ru.maks.mypostgres.ui;

import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public abstract class Config {
    protected WebDriver webDriver;
    protected WebDriverWait webDriverWait;

    @BeforeEach
    public void setup(){
        WebDriverManager.chromedriver().setup();

        this.webDriver = new ChromeDriver();
        this.webDriver.manage().window().maximize();
        this.webDriverWait = new WebDriverWait(webDriver, Duration.ofSeconds(3));
    }
    public void openURL(String URL){
        webDriver.get(URL);
    }
}
