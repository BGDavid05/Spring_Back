package hu.labvizsga.spring;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@Component
public class SchemaCreator {

    private final DataSource dataSource;

    public SchemaCreator(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @PostConstruct
    public void init() {
        try (Connection connection = dataSource.getConnection();
             Statement stmt = connection.createStatement()) {

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS contacts (" +
                "id BIGINT PRIMARY KEY AUTO_INCREMENT, " +
                "name VARCHAR(255), " +
                "phone VARCHAR(50))"
            );

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS cim (" +
                "id BIGINT PRIMARY KEY AUTO_INCREMENT, " +
                "contact_id BIGINT, " +
                "street VARCHAR(255), " +
                "city VARCHAR(255), " +
                "zip VARCHAR(20), " +
                "FOREIGN KEY (contact_id) REFERENCES contacts(id))"
            );

            stmt.executeUpdate(
                "INSERT INTO contacts (name, phone) VALUES ('Kiss János', '06301234567')"
            );
            stmt.executeUpdate(
                "INSERT INTO contacts (name, phone) VALUES ('Nagy Éva', '06209876543')"
            );

            stmt.executeUpdate(
                "INSERT INTO cim (contact_id, street, city, zip) VALUES (1, 'Fő utca 1', 'Budapest', '1011')"
            );
            stmt.executeUpdate(
                "INSERT INTO cim (contact_id, street, city, zip) VALUES (2, 'Petőfi út 5', 'Debrecen', '4025')"
            );

        } catch (SQLException e) {
            throw new RuntimeException("Schema initialization failed", e);
        }
    }
}
