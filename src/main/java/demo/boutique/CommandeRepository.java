package demo.boutique;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class CommandeRepository {

    private final JdbcClient jdbc;

    public CommandeRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public void enregistrer(int total) {
        jdbc.sql("insert into commande (total) values (?)").param(total).update();
    }

    public int nombre() {
        return jdbc.sql("select count(*) from commande").query(Integer.class).single();
    }
}
