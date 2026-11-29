class Customer {
    private int customerId;
    private String name;

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Show {
    private int showId;
    private String movieName;
    private String time;

    public Show(int showId, String movieName, String time) {
        this.showId = showId;
        this.movieName = movieName;
        this.time = time;
    }

    public String getMovieName() {
        return movieName;
    }
}

class Booking {
    private int bookingId;
    private Customer customer;
    private Show show;
    private double amount;

    public Booking(
        int bookingId,
        Customer customer,
        Show show,
        double amount
    ) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.show = show;
        this.amount = amount;
    }

    public void displayBooking() {
        System.out.println(
            "Customer: " + customer.getName()
        );

        System.out.println(
            "Movie: " + show.getMovieName()
        );

        System.out.println(
            "Amount: " + amount
        );
    }
}

public class Implementation {
    public static void main(String[] args) {

        Customer customer =
            new Customer(1, "Renuka");

        Show show =
            new Show(101, "Interstellar", "7 PM");

        Booking booking =
            new Booking(1001, customer, show, 500);

        booking.displayBooking();
    }
}

/*
OUTPUT:
Customer: Renuka
Movie: Interstellar
Amount: 500.0
*/