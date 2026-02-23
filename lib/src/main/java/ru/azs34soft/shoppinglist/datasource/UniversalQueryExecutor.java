package ru.azs34soft.shoppinglist.datasource;

import com.zaxxer.hikari.HikariDataSource;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@AllArgsConstructor
@Component
public class UniversalQueryExecutor {
    private final HikariDataSource dataSource;


    public ResultSet executeSelect(String sql, Object[] params) {


        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            if (params != null) {
                for (int i = 0; i < params.length; i++) {
                    statement.setObject(i + 1, params[i]);
                }
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error executing SELECT query", e);
        }
    }

    public void executeUpdate(String sql, Object[] params) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            if (params != null) {
                for (int i = 0; i < params.length; i++) {
                    statement.setObject(i + 1, params[i]);
                }
            }

            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error executing UPDATE/INSERT/DELETE query", e);
        }
    }

    public Object executeScalar(String sql, Object[] params) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            if (params != null) {
                for (int i = 0; i < params.length; i++) {
                    statement.setObject(i + 1, params[i]);
                }
            }

            if (resultSet.next()) {
                return resultSet.getObject(1);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Error executing scalar query", e);
        }
    }
}