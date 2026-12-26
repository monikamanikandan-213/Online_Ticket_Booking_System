import java.util.ArrayList;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<movies> m = new ArrayList<>();
        ArrayList<booking> b = new ArrayList<>();
        int bookingId=1001;
        m.add(new movies(101, "Avatar", "English", 200, 50));
        m.add(new movies(102, "Leo", "Tamil", 180, 40));
        m.add(new movies(103, "Jawan", "Hindi", 150, 30));

        int choice;

        do {
            System.out.println("\n===== ONLINE TICKET BOOKING =====");
            System.out.println("1. View Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. View Booking History");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

case 1:
                    System.out.println("\n===== AVAILABLE MOVIES =====");

                    for (int i = 0; i < m.size(); i++) {
                        movies m1 = m.get(i);
                        m1.displaymovie();
                        System.out.println("----------------------");
                    }
                    break;

case 2:

    System.out.print("Enter Movie ID: ");
    int id = sc.nextInt();
    movies selectedMovie = null;
    for (int i = 0; i < m.size(); i++) {
        if (m.get(i).movieId == id) {
            selectedMovie = m.get(i);
            break;
        }
    }

    if (selectedMovie == null) {
        System.out.println("Movie not found!");
        break;
    }

    System.out.println("Movie: " + selectedMovie.movieName);
    System.out.println("Available Seats: " + selectedMovie.availableSeats);

    System.out.print("Enter number of tickets: ");
    int count = sc.nextInt();

    if (count <= 0) {
        System.out.println("Invalid ticket count!");
    }
    else if (count > selectedMovie.availableSeats) {
        System.out.println("Not enough seats available!");
    }
    else {

        double amount = count * selectedMovie.ticketPrice;

        selectedMovie.availableSeats -= count;

        booking b1 = new booking(
            bookingId,
            id,
            selectedMovie.movieName,
            count,
            amount
        );

        b.add(b1);

        System.out.println("\nBooking Successful!");
        b1.displaybooking();

        bookingId++;
    }

    break;

case 3:
    System.out.print("Enter Booking ID: ");
    int cancelId = sc.nextInt();

    booking cancelBooking = null;

    for (int i = 0; i < b.size(); i++) {
        if (b.get(i).bookingId == cancelId) {
            cancelBooking = b.get(i);
            break;
        }
    }

    if (cancelBooking == null) {
        System.out.println("Booking not found!");
        break;
    }

    for (int i = 0; i < m.size(); i++) {
        if (m.get(i).movieId == cancelBooking.movieId) {
            m.get(i).availableSeats += cancelBooking.tickets;
            break;
        }
    }

    b.remove(cancelBooking);

    System.out.println("Booking Cancelled Successfully!");
    break;

case 4:
    if (b.size() == 0) {
        System.out.println("No Booking History Found!");
    } else {
        System.out.println("\n===== BOOKING HISTORY =====");

        for (int i = 0; i < b.size(); i++) {
            b.get(i).displaybooking();
            System.out.println("----------------------");
        }
    }
    break;
                case 5:
                    System.out.println("Thank you for using our application!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}