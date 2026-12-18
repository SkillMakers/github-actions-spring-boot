package demo.boutique;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

@SpringBootTest
@Testcontainers
class CommandeIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:18-alpine");

    @Autowired
    CommandeRepository commandes;

    @Test
    @DisplayName("Une commande enregistrée se retrouve dans un vrai PostgreSQL")
    void commandeEnregistree() {
        // GIVEN
        int avant = commandes.nombre();

        // WHEN
        commandes.enregistrer(90);

        // THEN
        assertEquals(avant + 1, commandes.nombre());
    }
}
