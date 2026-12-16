package v3;

import v2.Guitar;
import v3.enumere.InstrumentType;
import v3.inventaire.Inventory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Client de test simple pour vérifier le fonctionnement global.
 */
public class Client {

    public static void main(String[] args) {
        Inventory inventory = new Inventory();

        // 1. Initialisation du stock d'instruments
        initialiserInventaire(inventory);

        // 2. Création des critères de recherche pour une Guitare Fender à 6 cordes
        Map<String, Object> criteresRecherche = new HashMap<>();
        criteresRecherche.put("instrumentType", InstrumentType.GUITAR);
        criteresRecherche.put("marque", "Fender");
        criteresRecherche.put("nbCordes", 6);

        InstrumentSpec specRecherche = new InstrumentSpec(criteresRecherche);

        // 3. Exécution de la recherche
        System.out.println("=== Recherche : Guitare Fender à 6 cordes ===");
        List<Instrument> resultats = inventory.search(specRecherche);

        if (!resultats.isEmpty()) {
            for (Instrument inst : resultats) {
                System.out.println("Trouvé : " + inst);
            }
        } else {
            System.out.println("Aucun instrument ne correspond aux critères.");
        }

        // 4. Autre recherche : Trouver toutes les Mandolines
        Map<String, Object> rechercheMandoline = new HashMap<>();
        rechercheMandoline.put("instrumentType", InstrumentType.MANDOLIN);

        System.out.println("\n=== Recherche : Toutes les Mandolines ===");
        List<Instrument> mandolines = inventory.search(new InstrumentSpec(rechercheMandoline));

        for (Instrument m : mandolines) {
            System.out.println("Trouvé : " + m);
        }
    }

    private static void initialiserInventaire(Inventory inventory) {
        // Guitare 1
        Map<String, Object> propsGuitare1 = new HashMap<>();
        propsGuitare1.put("instrumentType", InstrumentType.GUITAR);
        propsGuitare1.put("marque", "Fender");
        propsGuitare1.put("modele", "Stratocaster");
        propsGuitare1.put("nbCordes", 6);
        inventory.addInstrument(new Guitar("V12345", 1499.99, new InstrumentSpec(propsGuitare1)));

        // Guitare 2 (Gibson 12 cordes)
        Map<String, Object> propsGuitare2 = new HashMap<>();
        propsGuitare2.put("instrumentType", InstrumentType.GUITAR);
        propsGuitare2.put("marque", "Gibson");
        propsGuitare2.put("nbCordes", 12);
        inventory.addInstrument(new Guitar("V67890", 1899.50, new InstrumentSpec(propsGuitare2)));

        // Mandoline
        Map<String, Object> propsMandoline = new HashMap<>();
        propsMandoline.put("instrumentType", InstrumentType.MANDOLIN);
        propsMandoline.put("marque", "Gibson");
        propsMandoline.put("style", "F-Style");
        inventory.addInstrument(new Mandolin("M98765", 650.00, new InstrumentSpec(propsMandoline)));
    }
}