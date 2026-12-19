package demo.boutique;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class PrixController {

    private final PrixService prix;
    private final CommandeRepository commandes;

    PrixController(PrixService prix, CommandeRepository commandes) {
        this.prix = prix;
        this.commandes = commandes;
    }

    @GetMapping("/total")
    int total(@RequestParam int montant, @RequestParam int remise) {
        return prix.total(montant, remise);
    }

    @GetMapping("/commandes/nombre")
    int nombre() {
        return commandes.nombre();
    }
}
