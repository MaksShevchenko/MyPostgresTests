package ru.maks.mypostgres.api.tests;

import org.junit.jupiter.api.Test;
import ru.maks.mypostgres.api.config.Config;
import java.sql.ResultSet;
import java.sql.SQLException;
import static io.restassured.RestAssured.given;

public class DeletePersonTest {

    @Test
    void deletePerson() throws SQLException {
        ResultSet rs = Config.executeQuerry("""
                SELECT telephone
                FROM persons 
                WHERE telephone = '9059051122'
               """);
        rs.next();
        while (rs.next()){
            String telephone = rs.getString("telephone");
            System.out.println(telephone);
            System.out.println("-----------");
        }
        given().when().delete("/persons/9").then().statusCode(204);
    }
}
