package com.eazybytes.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
public class CustomConfig {

    @Bean
    public DataSource dataSource() {
        // This overrides the autoconfigured datasource with a simple local bean.
        return new DriverManagerDataSource();
    }
}
