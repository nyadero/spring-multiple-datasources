package com.bronyst.spring_multiple_datasource.config;

import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DatabaseDriver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
public class MysqlDatasourceConfig {

    @ConfigurationProperties("spring.datasource.mysql")
    @Bean
    public DataSourceProperties getDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean("mysqlDatasource")
    @Primary
    public DataSource  getDataSource() {
//        DriverManagerDataSource dataSource = new DriverManagerDataSource();
//        dataSource.setDriverClassName(getPgDataSourceProperties().getDriverClassName());
//        dataSource.setUrl(getPgDataSourceProperties().getUrl());
//        dataSource.setUsername(getPgDataSourceProperties().getUsername());
//        dataSource.setPassword(getPgDataSourceProperties().getPassword());
        return getDataSourceProperties().initializeDataSourceBuilder().build();
    }
}
