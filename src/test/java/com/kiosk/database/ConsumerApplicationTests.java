package com.kiosk.database;

import javax.sql.DataSource;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DatabaseConnectionTest  {
	@Autowired
    DataSource dataSource;
	@Test
    void dbShouldConnect() throws Exception {
        assertNotNull(dataSource.getConnection());
    }

}
