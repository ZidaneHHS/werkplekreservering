package nl.rijk.werkplekreservering.model;

/**
 * Vertegenwoordigt een afdeling binnen de organisatie.
 * Meerdere medewerkers kunnen aan dezelfde afdeling
 * gekoppeld worden.
 */
public class Afdeling {

    // Private attributen voor encapsulation.
    // Het ID kan na het aanmaken niet meer gewijzigd worden.
    private final int afdelingId;
    private String naam;

    // Constructor voor het aanmaken van een afdeling.
    public Afdeling(int afdelingId, String naam) {
        this.afdelingId = afdelingId;
        setNaam(naam);
    }

    public int getAfdelingId() {
        return afdelingId;
    }

    public String getNaam() {
        return naam;
    }

    // Controleert of de afdelingsnaam geldig is.
    // Hierdoor voorkomen we afdelingen zonder naam.
    public void setNaam(String naam) {
        if (naam == null || naam.isBlank()) {
            throw new IllegalArgumentException(
                    "Afdelingsnaam mag niet leeg zijn."
            );
        }

        this.naam = naam;
    }

    // Geeft een leesbare weergave van de afdeling terug.
    @Override
    public String toString() {
        return afdelingId + " - " + naam;
    }
}
