package ru.maks.mypostgres.api.tests;

import org.example.util.DataBaseUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;

public class ConnectionTest {

    //Тест подключения к базе
    @Test
    void checkDataBaseConnection() throws SQLException {
        Assertions.assertNotNull(DataBaseUtil.getConnection());
    }
}



//pgAdmin установить
//подключиться к базе, добавить туда таблицы и через БД написать запросы и отправить данные(в ИДЕЕ)
//rest assured запросы
