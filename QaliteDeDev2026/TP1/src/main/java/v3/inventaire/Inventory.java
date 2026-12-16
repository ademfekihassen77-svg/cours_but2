package v3.inventaire.;

import v3.instrument.Instrument;
import v3.instrument.InstrumentSpec;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Instrument> instruments;

    public Inventory() {
        instruments = new ArrayList<>();
    }

    public void addInstrument(String serialNumber, double price, InstrumentSpec spec) {
        String instrumentType = (String) spec.getProperty("instrumentType");
        Instrument instrument;

        if ("Guitar".equalsIgnoreCase(instrumentType)) {
            instrument = new Guitar(serialNumber, price, spec);
        } else if ("Mandolin".equalsIgnoreCase(instrumentType)) {
            instrument = new Mandolin(serialNumber, price, spec);
        } else {
            throw new IllegalArgumentException("Type d'instrument inconnu : " + instrumentType);
        }
        instruments.add(instrument);
    }

    public List<Instrument> search(InstrumentSpec searchSpec) {
        List<Instrument> matching = new ArrayList<>();
        for (Instrument instrument : instruments) {
            if (instrument.getInstrumentSpec().matches(searchSpec)) {
                matching.add(instrument);
            }
        }
        return matching;
    }
}