package com.litebank;

import com.zaxxer.hikari.HikariDataSource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.Connection;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class LiteBankApplicationTests {

    @Test
    void contextLoads() {
    }
    @Test
    void testCanConnectToDatabase(){
        try(HikariDataSource hikariDataSource = new HikariDataSource()){
            hikariDataSource.setJdbcUrl("jdbc:postgresql://localhost/lite_bank");
            hikariDataSource.setUsername("postgres");
            hikariDataSource.setPassword("admin2008");
            Connection connection = hikariDataSource.getConnection();
            assertNotNull(connection);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
