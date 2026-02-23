package ru.azs34soft.shoppinglist.config.datasource;

import com.zaxxer.hikari.HikariDataSource;
import lombok.AllArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
@ConfigurationProperties(prefix = "shopping-list.datasource.primary")
@AllArgsConstructor
public class Primary {

    private String url;
    private String username;
    private String password;
    private String driverClassName;

    @Bean
    @ConfigurationProperties(prefix = "shopping-list.datasource.primary.hikari")
    public DataSource primaryDataSource() {
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        dataSource.setDriverClassName(driverClassName);
        return dataSource;
    }
}