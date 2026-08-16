package ru.maks.mypostgres.api.tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import ru.maks.mypostgres.api.dto.Person;

public class BaseTest {
    protected Person person;

    @BeforeAll
    public static void beforeAll(){
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
    @BeforeEach
    public void setup(){
        RestAssured.baseURI = "http://localhost:8080";
        person = new Person();
    }



}


//Паттерн фабрика, синглтон, билдер - попробовать применить. Обосновать выбор патерна и показать 3 вида этого патерна в приложении.
// Smoke тестирование - читать. Sanity - тестирование читать.
//пн 10 утра занятие