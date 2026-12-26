public class booking {

    int bookingId;
    int movieId;
    String movieName;
    int tickets;
    double totalAmount;

    booking(int bookingId, int movieId, String movieName,
            int tickets, double totalAmount) {

        this.bookingId = bookingId;
        this.movieId = movieId;
        this.movieName = movieName;
        this.tickets = tickets;
        this.totalAmount = totalAmount;
    }

    void displaybooking() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Movie: " + movieName);
        System.out.println("Tickets: " + tickets);
        System.out.println("Total Amount: " + totalAmount);
    }
}