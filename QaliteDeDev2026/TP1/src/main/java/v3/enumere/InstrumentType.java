package v3.enumere;

/**
 * Énumération représentant les différents types d'instruments.
 */
public enum InstrumentType {
    GUITAR("Guitare"),
    MANDOLIN("Mandoline"),
    BANJO("Banjo"),
    DOBRO("Dobro"),
    FIDDLE("Violon"),
    BASS("Basse");

    private final String nom;

    InstrumentType(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return nom;
    }
}