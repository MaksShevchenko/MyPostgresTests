package ru.maks.mypostgres.api.tests;

import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.example.util.DataBaseUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.sql.ResultSet;
import java.sql.SQLException;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;

public class AddPersonTest {
    @Test
    void postAddPerson() throws SQLException {
        String json = ("""
                {
                  "firstName": "Валера",
                  "lastName": "Сидоров",
                  "address": "улица Майская, дом 3",
                  "city": "Омск",
                  "telephone": "9059051122"
                }
                """);
        RequestSpecification request = given().contentType(ContentType.JSON).body(json);
        ResponseSpecification responsespec = given().then().statusCode(201).body("city",equalTo("Омск"));
        ValidatableResponse response = given().spec(request).post("/persons").then().spec(responsespec);
        ResultSet rs = DataBaseUtil.executeQuerry("""
                SELECT first_name
                FROM persons
                WHERE first_name = 'Валера'
                """);
        rs.next();
        String firstname = rs.getString("first_name");
        Assertions.assertEquals(firstname, "Валера");
    }
}
