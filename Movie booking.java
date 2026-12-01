import java.util.*;

class Movie {
    int movieId;
    String movieName;
    double price;
    int availableSeats;

    Movie(int id, String name, double price, int seats) {
        this.movieId = id;
        this.movieName = name;
        this.price = price;
        this.availableSeats = seats;
    }

    void displayMovie() {
        System.out.println(movieId + "\t" + movieName +
                "\tRs." + price + "\t" + availableSeats);
    }
}

class Booking {
    int bookingId;
    String customerName;
    String movieName;
    int seats;
    double totalAmount;

    Booking(int id, String customer, String movie,
            int seats, double amount) {
        this.bookingId = id;
        this.customerName = customer;
        this.movieName = movie;
        this.seats = seats;
        this.totalAmount = amount;
    }

    void displayBooking() {
        System.out.println("\nBooking ID: " + bookingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Movie: " + movieName);
        System.out.println("Seats: " + seats);
        System.out.println("Total: Rs." + totalAmount);
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Movie> movies = new ArrayList<>();
    static HashMap<Integer, Booking> bookings = new HashMap<>();

    static int bookingCounter = 1001;

    static int getNumber(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number!");
            }
        }
    }

    static void addMovies() {
        movies.add(new Movie(1, "Avengers", 200, 50));
        movies.add(new Movie(2, "Pushpa 2", 180, 40));
        movies.add(new Movie(3, "KGF 2", 150, 30));
        movies.add(new Movie(4, "Salaar", 170, 35));
    }

    static void displayMovies() {
        System.out.println("\n===== AVAILABLE MOVIES =====");
        System.out.println("ID\tMovie\t\tPrice\tSeats");

        for (Movie m : movies) {
            m.displayMovie();
        }
    }

    static void bookTicket() {
        displayMovies();

        int id = getNumber("\nEnter Movie ID: ");

        Movie selected = null;

        for (Movie m : movies) {
            if (m.movieId == id) {
                selected = m;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Invalid Movie ID!");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        int seats = getNumber("Enter Number of Seats: ");

        if (seats <= 0) {
            System.out.println("Invalid seat count!");
            return;
        }

        if (seats > selected.availableSeats) {
            System.out.println("Not enough seats available!");
            return;
        }

        double total = seats * selected.price;

        selected.availableSeats -= seats;

        Booking b = new Booking(
                bookingCounter,
                name,
                selected.movieName,
                seats,
                total
        );

        bookings.put(bookingCounter, b);

        System.out.println("\nTicket Booked Successfully!");
        System.out.println("Booking ID: " + bookingCounter);
        System.out.println("Total Amount: Rs." + total);

        bookingCounter++;
    }

    static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings available!");
            return;
        }

        System.out.println("\n===== ALL BOOKINGS =====");

        for (Booking b : bookings.values()) {
            b.displayBooking();
        }
    }

    static void searchBooking() {
        int id = getNumber("Enter Booking ID: ");

        Booking b = bookings.get(id);

        if (b != null) {
            System.out.println("\nBooking Found!");
            b.displayBooking();
        } else {
            System.out.println("Booking Not Found!");
        }
    }

    static void cancelBooking() {
        int id = getNumber("Enter Booking ID to Cancel: ");

        Booking b = bookings.remove(id);

        if (b != null) {
            for (Movie m : movies) {
                if (m.movieName.equals(b.movieName)) {
                    m.availableSeats += b.seats;
                    break;
                }
            }

            System.out.println("Booking Cancelled Successfully!");
        } else {
            System.out.println("Invalid Booking ID!");
        }
    }

    public static void main(String[] args) {

        addMovies();

        while (true) {

            System.out.println("\n==============================");
            System.out.println("  MOVIE TICKET BOOKING SYSTEM");
            System.out.println("==============================");

            System.out.println("1. Display Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. View All Bookings");
            System.out.println("4. Search Booking");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");

            int choice = getNumber("Enter Your Choice: ");

            switch (choice) {

                case 1:
                    displayMovies();
                    break;

                case 2:
                    bookTicket();
                    break;

                case 3:
                    viewBookings();
                    break;

                case 4:
                    searchBooking();
                    break;

                case 5:
                    cancelBooking();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
