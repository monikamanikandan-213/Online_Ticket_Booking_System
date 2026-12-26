public class movies {

    int movieId;
    String movieName;
    String language;
    double ticketPrice;
    int totalSeats;
    int availableSeats;

    movies(int movieId, String movieName, String language,
          double ticketPrice, int totalSeats) {

        this.movieId = movieId;
        this.movieName = movieName;
        this.language = language;
        this.ticketPrice = ticketPrice;
        this.totalSeats = totalSeats;
        this.availableSeats=totalSeats;
    }

    void displaymovie() {
        System.out.println("Movie ID: " + movieId);
        System.out.println("Movie Name: " + movieName);
        System.out.println("Language: " + language);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Total Seats: " + totalSeats);
        System.out.println("Available Seats: " + availableSeats);
    }
}