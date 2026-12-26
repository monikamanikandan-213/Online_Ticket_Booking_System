**Online Movie Ticket Booking System**



***Project Overview***

The Online Movie Ticket Booking System is a console-based Java application that allows users to view available movies, book movie tickets, cancel bookings, and view booking history.



This project is developed using Core Java concepts to understand how real-world booking applications work.



***Features***



View Movies: Display available movies with their ID, name, language, ticket price, and seat availability.

Book Tickets: Book tickets by entering the movie ID and number of tickets.

Cancel Tickets: Cancel an existing booking using its booking ID.

View Booking History: Display all successful bookings.

Exit: Exit the application.



***Technologies Used***



\- Java

\- VS Code

\- ArrayList

\- Object-Oriented Programming (OOP)



***Java Concepts Used***



\- Classes and Objects

\- Constructors

\- ArrayList

\- For Loops

\- Switch Statements

\- Conditional Statements

\- Methods

\- Object References



***Project Structure***



Online-Movie-Ticket-Booking-System/

│

├── main.java

├── movies.java

├── Booking.java

└── README.md



***Code Explanation***



1\. movies.java – Movie Details



Defines the movies class to store movie information.



Contains variables for movie ID, movie name, language, ticket price, total seats, and available seats.



Uses a constructor to initialize movie details.



Contains a displaymovie() method to display movie information.



2\. booking.java – Booking Details



Defines the Booking class to store individual booking information.



Contains booking ID, movie ID, movie name, number of tickets, and total amount.



Uses a constructor to initialize booking details.



Contains a displaybooking() method to display booking information.



3\. main.java – Main Application



Contains the main method, which starts the application.



Uses an ArrayList to store multiple movie objects and another ArrayList to store booking objects.



Uses a Scanner to get input from the user.



Implements a menu-driven application using a do-while loop and switch statement.



Menu Operations:



Case 1: Displays all available movies using a for loop.



Case 2: Finds the selected movie using its ID, checks seat availability, calculates the ticket amount, creates a booking object, and updates available seats.



Case 3: Finds a booking using its booking ID, restores the available seats, and removes the cancelled booking.



Case 4: Displays all stored booking details by iterating through the booking ArrayList.



Case 5: Exits the application.



***Learning Outcome***



Through this project, I gained practical experience in Java programming, object-oriented concepts, ArrayList operations, and implementing basic booking and cancellation functionalities.



***Author:***

**Monika M**

