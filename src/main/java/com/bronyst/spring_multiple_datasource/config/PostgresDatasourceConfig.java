package com.bronyst.spring_multiple_datasource.config;

import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class PostgresDatasourceConfig {

    @ConfigurationProperties("spring.datasource.pg")
    @Bean
    public DataSourceProperties getPgDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean("pgDataSource")
    public DataSource pgDataSource() {
        return getPgDataSourceProperties().initializeDataSourceBuilder().build();
    }
}
