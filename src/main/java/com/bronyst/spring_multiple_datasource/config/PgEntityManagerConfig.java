package com.bronyst.spring_multiple_datasource.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
@EnableTransactionManagement
@Configuration
@EnableJpaRepositories(
        entityManagerFactoryRef = "pgEntityManagerFactory",
        basePackages = "com.bronyst.spring_multiple_datasource.order_repository",
        transactionManagerRef = "pgTransactionManager"
)
public class PgEntityManagerConfig {

    @Bean
    public LocalContainerEntityManagerFactoryBean pgEntityManagerFactory(
            EntityManagerFactoryBuilder  builder,
            @Qualifier("pgDataSource") DataSource dataSource
    ) {
        return builder.dataSource(dataSource)
                .packages("com.bronyst.spring_multiple_datasource.order_entities")
                .build();
    }

    @Bean
    public PlatformTransactionManager pgTransactionManager(@Qualifier("pgEntityManagerFactory") LocalContainerEntityManagerFactoryBean pgEntityManagerFactory) {
        return new JpaTransactionManager(pgEntityManagerFactory.getObject());
    }
}
