package demo.boutique;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PrixServiceTest {

    @Test
    @DisplayName("10 % de remise sur 100 € : le client paie 90 €")
    void remiseDeduite() {
        // GIVEN
        PrixService prix = new PrixService();

        // WHEN
        int total = prix.total(100, 10);

        // THEN
        assertEquals(90, total);
    }
}
