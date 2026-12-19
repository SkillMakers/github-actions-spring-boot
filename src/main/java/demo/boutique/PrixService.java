package demo.boutique;

import org.springframework.stereotype.Service;

@Service
public class PrixService {

    /** Prix à payer, remise en pourcentage déduite. Calcul simplifié pour la démo : euros entiers, remise de 0 à 100. */
    public int total(int montant, int remise) {
        return montant - montant * remise / 100;
    }
}
