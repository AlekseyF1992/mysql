package ru.netology.web.db;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbHelper {

    // Подключаюсь к MySQL на ВМ
    private static final String URL = "jdbc:mysql://217.25.88.206:3306/app";
    private static final String USER = "app";
    private static final String PASSWORD = "pass";

    private Connection getConn() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Общий метод для получения одного значения по SQL-запросу с параметрами
    private String querySingleValue(String sql, Object... params) {
        try (Connection conn = getConn()) {
            var runner = new QueryRunner();
            return runner.query(conn, sql, new ScalarHandler<String>(), params);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при выполнении запроса к БД", e);
        }
    }

    // проверяем последний код подтверждения auth_codes
    public String getVerificationCode(String login) {
        var sql = "SELECT ac.code FROM auth_codes ac " +
                "JOIN users u ON ac.user_id = u.id " +
                "WHERE u.login = ? " +
                "ORDER BY ac.created DESC LIMIT 1";
        return querySingleValue(sql, login);
    }

    // Проверяем статус пользователя из таблицы users
    public String getUserStatus(String login) {
        var sql = "SELECT status FROM users WHERE login = ?";
        return querySingleValue(sql, login);
    }
}