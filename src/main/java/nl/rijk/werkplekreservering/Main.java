package nl.rijk.werkplekreservering;

import nl.rijk.werkplekreservering.model.Afdeling;
import nl.rijk.werkplekreservering.model.Account;
import nl.rijk.werkplekreservering.model.Medewerker;
import nl.rijk.werkplekreservering.model.Beheerder;

/**
 * Startpunt van het Rijks Werkplekreserveringssysteem.
 *
 * Tijdens deze ontwikkelfase wordt de Main-class gebruikt
 * om de werking van de eerste vier domeinclasses te testen.
 * Later wordt hier het gebruikersmenu gestart.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("Rijks Werkplekreserveringssysteem");
        System.out.println("====================================");

        // Test 1: aanmaken van afdelingen.
        Afdeling ict = new Afdeling(1, "ICT");

        Afdeling facilitair = new Afdeling(
                2, "Facilitair Management"
        );


        // Test 2: aanmaken van actieve accounts.
        Account account1 = new Account(
                1, "jan.jansen"
        );
        

        Account account2 = new Account(
                2, "sara.devries"
        );

        // Test 3: medewerker koppelen aan een afdeling
        // en een account via de constructor.
        Medewerker medewerker = new Medewerker(
                1,
                "Jan Jansen",
                "jan.jansen@example.com",
                ict,
                account1
        );

        // Test 4: aanmaken van een beheerder.
        // Het referentietype is Medewerker, maar het
        // daadwerkelijke object is een Beheerder.
        // Hiermee demonstreren we polymorfisme.
        Medewerker beheerder = new Beheerder(
                2,
                "Sara de Vries",
                "sara.devries@example.com",
                facilitair,
                account2
        );

        System.out.println("\n--- Medewerkers ---");

        System.out.println(medewerker);
        System.out.println(beheerder);

        // Test 5: controleren van verschillende autorisaties.
        System.out.println("\n--- Autorisaties ---");

        System.out.println(
                "Medewerker mag reserveren: "
                        + medewerker.magReserveren()
        );

        System.out.println(
                "Medewerker mag beheren: "
                        + medewerker.magBeheren()
        );

        // Java voert hier de overschreven methode
        // uit de subclass Beheerder uit.
        System.out.println(
                "Beheerder mag beheren: "
                        + beheerder.magBeheren()
        );

        // Test 6: controleren of een gedeactiveerd account
        // ervoor zorgt dat reserveren niet meer mogelijk is.
        System.out.println("\n--- Account deactiveren ---");

        account1.deactiveren();

        System.out.println(
                "Account actief: "
                        + account1.isActief()
        );

        System.out.println(
                "Medewerker mag reserveren: "
                        + medewerker.magReserveren()
        );

        // Test 7: controleren of de medewerker opnieuw
        // mag reserveren na het activeren van het account.
        System.out.println("\n--- Account activeren ---");

        account1.activeren();

        System.out.println(
                "Medewerker mag reserveren: "
                        + medewerker.magReserveren()
        );

        // Test 8: bewust een ongeldige naam invoeren.
        // Met try-catch wordt de fout netjes afgehandeld
        // zonder dat de volledige applicatie stopt.
        System.out.println("\n--- Validatie ---");

        try {
            medewerker.setNaam("");
        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Validatiefout: " + e.getMessage()
            );
        }

        System.out.println("\nTestprogramma afgerond.");
    }

    
}
