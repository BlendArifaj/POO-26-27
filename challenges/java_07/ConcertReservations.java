package challenges.java_07;

import java.util.ArrayList;

public class ConcertReservations {
    public static void main(String[] args) {
        Concert concert = new Concert(5);

        concert.reserve("A12", 3);
        concert.reserve("A12", 1);
        concert.reserve("B10", 3);
        concert.cancel("A12");
        concert.reserve("B10", 3);
    }
}

class Concert {
    private final int capacity;
    private final ArrayList<Reservation> reservations = new ArrayList<>();

    public Concert(int capacity) {
        this.capacity = capacity;
    }

    public void reserve(String code, int seats) {
        if (seats <= 0) {
            printResult("Reservation " + code + " rejected: seat count must be positive.");
        } else if (findReservation(code) != null) {
            printResult("Reservation " + code + " rejected: code is already in use.");
        } else if (seats > getAvailableSeats()) {
            printResult("Reservation " + code + " rejected: not enough seats.");
        } else {
            reservations.add(new Reservation(code, seats));
            printResult("Reservation " + code + " accepted.");
        }
    }

    public void cancel(String code) {
        Reservation reservation = findReservation(code);

        if (reservation == null) {
            printResult("Reservation " + code + " not found.");
            return;
        }

        reservations.remove(reservation);
        printResult("Reservation " + code + " canceled.");
    }

    public int getAvailableSeats() {
        int availableSeats = capacity;

        for (Reservation reservation : reservations) {
            availableSeats -= reservation.getSeats();
        }

        return availableSeats;
    }

    private Reservation findReservation(String code) {
        for (Reservation reservation : reservations) {
            if (reservation.getCode().equals(code)) {
                return reservation;
            }
        }

        return null;
    }

    private void printResult(String message) {
        System.out.println(message + " Available seats: " + getAvailableSeats());
    }
}

class Reservation {
    private final String code;
    private final int seats;

    public Reservation(String code, int seats) {
        this.code = code;
        this.seats = seats;
    }

    public String getCode() {
        return code;
    }

    public int getSeats() {
        return seats;
    }
}
