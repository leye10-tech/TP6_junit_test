package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
    private static final int PRICE = 50; // Une constante

    private TicketMachine machine; // l'objet à tester

    @BeforeEach
    public void setUp() {
        machine = new TicketMachine(PRICE); // On initialise l'objet à tester
    }

    @Test
    // S1 : le prix affiché correspond à l’initialisation.
    void priceIsCorrectlyInitialized() {
        // Paramètres : valeur attendue, valeur effective, message si erreur
        assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
    }

    @Test
    // S2 : la balance change quand on insère de l’argent
    void insertMoneyChangesBalance() {
        // GIVEN : une machine vierge (initialisée dans @BeforeEach)
        // WHEN On insère de l'argent
        machine.insertMoney(10);
        machine.insertMoney(20);
        // THEN La balance est mise à jour, les montants sont correctement additionnés
        assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
    }

    @Test
    // S3 : on n’imprime pas le ticket si le montant inséré est insuffisant
    void noTicketIfNotEnoughMoney() {
        // GIVEN : on insère moins que le prix
        machine.insertMoney(PRICE - 1);
        // WHEN / THEN : l'impression est refusée
        assertFalse(machine.printTicket(), "Le ticket ne doit pas être imprimé si le montant est insuffisant");
    }

    @Test
    // S4 : on imprime le ticket si le montant inséré est suffisant
    void ticketIfEnoughMoney() {
        // GIVEN : on insère exactement le prix
        machine.insertMoney(PRICE);
        // WHEN / THEN : l'impression est acceptée
        assertTrue(machine.printTicket(), "Le ticket doit être imprimé si le montant est suffisant");
    }

    @Test
    // S5 : quand on imprime un ticket, la balance est décrémentée du prix du ticket
    void printTicketDecreasesBalance() {
        // GIVEN : on insère plus que le prix
        machine.insertMoney(PRICE + 20);
        // WHEN : on imprime
        machine.printTicket();
        // THEN : il reste la différence dans la balance
        assertEquals(20, machine.getBalance(), "La balance doit être décrémentée du prix du ticket");
    }

    @Test
    // S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
    void totalUpdatedOnlyWhenTicketPrinted() {
        // GIVEN : on insère de l'argent
        machine.insertMoney(PRICE);
        // THEN : rien n'est encore collecté
        assertEquals(0, machine.getTotal(), "L'argent ne doit pas être collecté avant l'impression");
        // WHEN : on imprime
        machine.printTicket();
        // THEN : le prix est collecté
        assertEquals(PRICE, machine.getTotal(), "Le total doit être mis à jour à l'impression");
    }

    @Test
    // S6 (suite) : un ticket refusé ne doit pas modifier le total
    void totalNotUpdatedWhenTicketRefused() {
        machine.insertMoney(PRICE - 1);
        machine.printTicket();
        assertEquals(0, machine.getTotal(), "Le total ne doit pas changer si le ticket n'est pas imprimé");
    }

    @Test
    // S7 : refund() rend correctement la monnaie
    void refundGivesBackBalance() {
        // GIVEN : on insère de l'argent et on achète un ticket
        machine.insertMoney(PRICE + 30);
        machine.printTicket();
        // WHEN / THEN : on récupère ce qui n'a pas été consommé
        assertEquals(30, machine.refund(), "La monnaie rendue est incorrecte");
    }

    @Test
    // S8 : refund() remet la balance à zéro
    void refundResetsBalance() {
        machine.insertMoney(30);
        machine.refund();
        assertEquals(0, machine.getBalance(), "La balance doit être remise à zéro après remboursement");
    }

    @Test
    // S9 : on ne peut pas insérer un montant négatif
    void cannotInsertNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> machine.insertMoney(-10),
                "Insérer un montant négatif doit lever une exception");
    }

    @Test
    // S10 : on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
    void cannotCreateMachineWithNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new TicketMachine(-1),
                "Créer une machine avec un prix négatif doit lever une exception");
    }
}