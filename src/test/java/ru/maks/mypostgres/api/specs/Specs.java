package ru.maks.mypostgres.api.specs;

import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import ru.maks.mypostgres.api.dto.Person;

import static io.restassured.RestAssured.given;

//реализуем методы создания и удаления человека
public class Specs {
    public ValidatableResponse createPerson(Person person){
        return given()
                .contentType(ContentType.JSON)
                .body(person)
                .when()
                .post("/persons")
                .then();
    }

    public ValidatableResponse deletePerson(long id){
        return given()
                .when()
                .delete("/persons" + id)
                .then();
    }
}
