package iuh.fit.se.jdbcxml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class SpringPureJdbcxmlConfigApplication {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("databaseConfig.xml");
        DataSource dataSource = context.getBean(DataSource.class);

        try (Connection conn = dataSource.getConnection()) {
            System.out.println("✅ Kết nối thành công (XML Config): " + conn.getCatalog());
        } catch (SQLException e) {
            System.err.println("❌ Kết nối thất bại: " + e.getMessage());
        }
    }
}
