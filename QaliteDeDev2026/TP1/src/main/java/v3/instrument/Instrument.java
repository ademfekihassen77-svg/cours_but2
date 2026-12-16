package v3.instrument;

/**
 * Classe abstraite de base pour tous les instruments de musique.
 */
public abstract class Instrument {

    private String serialNumber;     // Numéro de série unique
    private double price;            // Prix de l'instrument
    private InstrumentSpec instrumentSpec; // Spécifications dynamiques (dictSpec)

    public Instrument(String serialNumber, double price, InstrumentSpec instrumentSpec) {
        this.serialNumber = serialNumber;
        this.price = price;
        this.instrumentSpec = instrumentSpec;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public InstrumentSpec getInstrumentSpec() {
        return instrumentSpec;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [N° Série = " + serialNumber
                + ", Prix = " + price + "€, " + instrumentSpec + "]";
    }
}