package nl.rijk.werkplekreservering.model;

import java.util.Objects;

/**
 * Vertegenwoordigt een medewerker binnen de organisatie.
 *
 * Een medewerker is gekoppeld aan een afdeling en een account.
 * Deze class vormt tevens de superclass van Beheerder.
 */
public class Medewerker {

    // Persoonsgegevens worden afgeschermd door encapsulation.
    private final int medewerkerId;
    private String naam;
    private String email;

    // Associaties uit het UML-klassendiagram.
    // Een medewerker verwijst naar een Afdeling en Account.
    private Afdeling afdeling;
    private final Account account;

    /**
     * Constructor voor het aanmaken van een medewerker.
     * Verplichte gegevens worden tijdens het aanmaken
     * gecontroleerd.
     */
    public Medewerker(
            int medewerkerId,
            String naam,
            String email,
            Afdeling afdeling,
            Account account
    ) {
        this.medewerkerId = medewerkerId;

        // Gebruik van setters om validatie centraal te houden.
        setNaam(naam);
        setEmail(email);
        setAfdeling(afdeling);

        // Een medewerker mag niet zonder account bestaan.
        this.account = Objects.requireNonNull(
                account,
                "Een medewerker moet een account hebben."
        );
    }

    public int getMedewerkerId() {
        return medewerkerId;
    }

    public String getNaam() {
        return naam;
    }

    // Voorkomt dat een medewerker een lege naam krijgt.
    public void setNaam(String naam) {
        if (naam == null || naam.isBlank()) {
            throw new IllegalArgumentException(
                    "Naam mag niet leeg zijn."
            );
        }

        this.naam = naam;
    }

    public String getEmail() {
        return email;
    }

    // Eenvoudige basisvalidatie van het e-mailadres.
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException(
                    "Ongeldig e-mailadres."
            );
        }

        this.email = email;
    }

    public Afdeling getAfdeling() {
        return afdeling;
    }

    // Bewaakt de verplichte relatie tussen medewerker
    // en afdeling uit het UML-klassendiagram.
    public void setAfdeling(Afdeling afdeling) {
        this.afdeling = Objects.requireNonNull(
                afdeling,
                "Een medewerker moet een afdeling hebben."
        );
    }

    public Account getAccount() {
        return account;
    }

    // Bedrijfsregel: alleen medewerkers met een actief
    // account mogen nieuwe reserveringen maken.
    public boolean magReserveren() {
        return account.isActief();
    }

    // Een gewone medewerker heeft geen beheerrechten.
    // Deze methode wordt overschreven in Beheerder.
    public boolean magBeheren() {
        return false;
    }

    // Geeft de standaardrol van een medewerker terug.
    public String getRol() {
        return "Medewerker";
    }

    // Geeft een leesbare weergave van de medewerker terug.
    @Override
    public String toString() {
        return medewerkerId + " | "
                + naam + " | "
                + email + " | "
                + afdeling.getNaam() + " | "
                + getRol();
    }
}
