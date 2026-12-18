package nl.rijk.werkplekreservering.model;

/**
 * Beheert de accountgegevens en accountstatus
 * van een medewerker.
 *
 * Accountgegevens zijn gescheiden van persoonsgegevens,
 * zodat een account gedeactiveerd kan worden zonder
 * de medewerker te verwijderen.
 */
public class Account {

    // Private attributen voor encapsulation.
    private final int accountId;
    private String gebruikersnaam;
    private boolean actief;

    // Een nieuw account is standaard actief.
    public Account(int accountId, String gebruikersnaam) {
        this.accountId = accountId;
        setGebruikersnaam(gebruikersnaam);
        this.actief = true;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getGebruikersnaam() {
        return gebruikersnaam;
    }

    // Valideert de gebruikersnaam voordat deze wordt opgeslagen.
    public void setGebruikersnaam(String gebruikersnaam) {
        if (gebruikersnaam == null ||
                gebruikersnaam.isBlank()) {

            throw new IllegalArgumentException(
                    "Gebruikersnaam mag niet leeg zijn."
            );
        }

        this.gebruikersnaam = gebruikersnaam;
    }

    public boolean isActief() {
        return actief;
    }

    // Accountstatus wordt via gecontroleerde methoden aangepast.
    public void activeren() {
        this.actief = true;
    }

    public void deactiveren() {
        this.actief = false;
    }

    @Override
    public String toString() {
        return gebruikersnaam + " | Actief: " + actief;
    }
}
