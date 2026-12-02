package ticketmachine;

/**
 * TicketMachine models a ticket machine that issues flat-fare tickets. The price of a ticket is specified via the
 * constructor. The machine checks that enough money has been inserted before printing a ticket, and refuses
 * non-positive amounts.
 *
 * @author David J. Barnes and Michael Kolling
 * @version 2006.03.30
 */
public class TicketMachine {
    // The price of a ticket from this machine.
    private final int price;
    // The amount of money entered by a customer so far.
    private int balance;
    // The total amount of money collected by this machine.
    private int total;

    /**
     * Create a machine that issues tickets of the given price.
     *
     * @param ticketCost the price of a ticket, > 0
     * @throws IllegalArgumentException if ticketCost is not positive
     */
    public TicketMachine(int ticketCost) {
        // S10 : test de validité du paramètre
        if (ticketCost <= 0) {
            throw new IllegalArgumentException("Ticket price must be positive");
        }
        price = ticketCost;
        balance = 0;
        total = 0;
    }

    /**
     * Return the price of a ticket.
     *
     * @return the price of tickets for this machine
     */
    public int getPrice() {
        return price;
    }

    /**
     * Return the total amount collected by the machine.
     *
     * @return the total amount collected by the machine.
     */
    public int getTotal() {
        return total;
    }

    /**
     * @return the amount of money already inserted for the next ticket.
     */
    public int getBalance() {
        return balance;
    }

    /**
     * Receive an amount of money in cents from a customer.
     *
     * @param amount the amount inserted, in cents (positive)
     * @throws IllegalArgumentException if amount is not positive
     */
    public void insertMoney(int amount) {
        // S9 : on refuse les montants négatifs (ou nuls)
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance = balance + amount;
    }

    /**
     * Refunds the balance to customer and resets the balance to zero.
     *
     * @return the amount refunded
     */
    public int refund() {
        int amountRefunded = balance; // S7 : on rend ce qui a été inséré et pas consommé
        balance = 0;                  // S8 : la balance repasse à zéro
        System.out.println("Je vous rends : " + amountRefunded + " centimes");
        return amountRefunded;
    }

    /**
     * Print a ticket if enough money has been inserted. Update the total collected and reduce the balance.
     *
     * @return vrai si le ticket a été imprimé, faux sinon
     */
    public boolean printTicket() {
        // S3 : pas assez d'argent -> on n'imprime pas
        if (balance < price) {
            return false;
        }
        // S4 : assez d'argent -> on imprime
        System.out.println("##################");
        System.out.println("# The BlueJ Line");
        System.out.println("# Ticket");
        System.out.println("# " + price + " cents.");
        System.out.println("##################");
        System.out.println();
        balance = balance - price; // S5 : la balance est décrémentée du prix
        total = total + price;     // S6 : l'argent est collecté au moment de l'impression
        return true;
    }
}