package ru.maks.mypostgres.api.tests;

import org.junit.jupiter.api.Test;
import ru.maks.mypostgres.api.config.Config;

import java.sql.ResultSet;
import java.sql.SQLException;

public class GetRequestAllTest {
    @Test
    void getRequest() throws SQLException {
        ResultSet rs = Config.executeQuerry("""
                SELECT *
                FROM persons
                ORDER BY id ASC
                """);
        while (rs.next()) {
            long id = rs.getLong("id");
            String firstname = rs.getString("first_name");
            String lastname = rs.getString("last_name");
            String address = rs.getString("address");
            String city  = rs.getString("city");
            String telephone = rs.getString("telephone");
            System.out.println(id);
            System.out.println(firstname);
            System.out.println(lastname);
            System.out.println(address);
            System.out.println(city);
            System.out.println(telephone);
            System.out.println("-----------");
        }

    }
}
