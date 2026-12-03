package challenges.java_07;

import java.util.Locale;

public class TransportTickets {
    public static void main(String[] args) {
        Ticket[] tickets = {
            new Ticket(2),
            new StudentTicket(3),
            new DayTicket(4)
        };

        printReceipt(tickets);
    }

    private static void printReceipt(Ticket[] tickets) {
        double total = 0;

        for (Ticket ticket : tickets) {
            double price = ticket.calculatePrice();
            System.out.printf(Locale.ROOT, "%s: %d zones, %.2f euros%n",
                    ticket.getType(), ticket.getZones(), price);
            total += price;
        }

        System.out.printf(Locale.ROOT, "Total: %.2f euros%n", total);
    }
}

class Ticket {
    private final int zones;

    public Ticket(int zones) {
        if (zones < 1 || zones > 4) {
            throw new IllegalArgumentException("Zones must be between 1 and 4.");
        }

        this.zones = zones;
    }

    public int getZones() {
        return zones;
    }

    public String getType() {
        return "Regular ticket";
    }

    public double calculatePrice() {
        return zones * 1.00;
    }
}

class StudentTicket extends Ticket {
    public StudentTicket(int zones) {
        super(zones);
    }

    @Override
    public String getType() {
        return "Student ticket";
    }

    @Override
    public double calculatePrice() {
        return getZones() * 0.50;
    }
}

class DayTicket extends Ticket {
    public DayTicket(int zones) {
        super(zones);
    }

    @Override
    public String getType() {
        return "Day ticket";
    }

    @Override
    public double calculatePrice() {
        return 3.00;
    }
}
