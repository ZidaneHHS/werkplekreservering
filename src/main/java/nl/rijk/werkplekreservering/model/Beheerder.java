package nl.rijk.werkplekreservering.model;

/**
 * Vertegenwoordigt een medewerker met beheerrechten.
 *
 * Beheerder erft de eigenschappen en methoden van Medewerker.
 * Hierdoor hoeven gemeenschappelijke persoonsgegevens
 * en accountfunctionaliteiten niet opnieuw geschreven te worden.
 */
public class Beheerder extends Medewerker {

    // Constructor van de subclass Beheerder.
    public Beheerder(
            int medewerkerId,
            String naam,
            String email,
            Afdeling afdeling,
            Account account
    ) {
        // Roept de constructor van de superclass aan.
        // Hierdoor worden bestaande attributen en validaties
        // uit Medewerker hergebruikt.
        super(
                medewerkerId,
                naam,
                email,
                afdeling,
                account
        );
    }

    // Overschrijft de standaardrol van Medewerker.
    @Override
    public String getRol() {
        return "Beheerder";
    }

    /**
     * Een beheerder mag voorzieningen beheren wanneer
     * het gekoppelde account actief is.
     *
     * Door method overriding toe te passen ontstaat
     * polymorfisme tussen Medewerker en Beheerder.
     */
    @Override
    public boolean magBeheren() {
        return getAccount().isActief();
    }
}
