package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Bean
    public DataSource dataSource() throws NamingException {
        Context ctx = new InitialContext();
        // Replace this with your WebLogic JNDI name
        return (DataSource) ctx.lookup("java:comp/env/jdbc/MyDataSource");
    }
}