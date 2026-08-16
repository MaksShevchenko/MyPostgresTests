package ru.maks.mypostgres.api.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Config {
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "1";
    public static final String URL_LOCAL = "http://localhost:8080/persons";
    //метод подключения к бд
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    //executeQuerry - выполнение sql запроса
    public static ResultSet executeQuerry(String sql) throws SQLException {
        return getConnection().createStatement().executeQuery(sql);
    }
    //возвращает значение int
    public static int executeUpdate(String sql) throws SQLException {
        return getConnection().createStatement().executeUpdate(sql);
    }
}
