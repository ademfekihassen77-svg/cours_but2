package v3;

import java.util.HashMap;
import java.util.Map;

/**
 * Gestion dynamique des spécifications d'un instrument via un dictionnaire (dictSpec).
 */
public class InstrumentSpec {

    private Map<String, Object> dictSpec;

    public InstrumentSpec(Map<String, Object> dictSpec) {
        if (dictSpec == null) {
            this.dictSpec = new HashMap<>();
        } else {
            this.dictSpec = new HashMap<>(dictSpec);
        }
    }

    public Object getProperty(String key) {
        return dictSpec.get(key);
    }

    public Map<String, Object> getDictSpec() {
        return dictSpec;
    }

    /**
     * Compare cette spécification avec celle d'une recherche.
     */
    public boolean matches(InstrumentSpec otherSpec) {
        if (otherSpec == null) {
            return false;
        }

        for (String key : otherSpec.getDictSpec().keySet()) {
            Object valeurRecherchee = otherSpec.getProperty(key);
            Object valeurActuelle = dictSpec.get(key);

            if (valeurActuelle == null || !valeurActuelle.equals(valeurRecherchee)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return dictSpec.toString();
    }
}