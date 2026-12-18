# TRAIN TICKET RESERVATION SYSTEM

## JAVA INTERNSHIP PROJECT DOCUMENTATION

### 1. INTERNSHIP DETAILS

Intern ID: CIS725  
Full Name: Ramya V  
Internship Duration: 4 Weeks  
Project Title: Train Ticket Reservation System

### 2. INTRODUCTION

The Train Ticket Reservation System is a Java-based application developed to manage basic railway ticket reservation operations.

The application provides facilities for viewing available trains, searching trains, passenger registration, ticket booking, ticket cancellation and viewing booking history.

It uses Java Database Connectivity (JDBC) to connect the Java application with a MySQL database for storing and retrieving information.

The system provides a menu-driven interface that allows users to perform different reservation operations efficiently.

### 3. OBJECTIVES

The primary objectives of this project are:

- To develop a menu-driven railway reservation application using Java.
- To display available train information.
- To provide train search facilities based on source and destination.
- To register passenger details.
- To allow passengers to book train tickets.
- To calculate the total ticket fare automatically.
- To maintain available seat information.
- To provide ticket cancellation facilities.
- To maintain passenger booking history.
- To understand JDBC connectivity and database management.

### 4. SYSTEM REQUIREMENTS

**Hardware Requirements**

- Computer or laptop.
- Minimum 4 GB RAM.
- Sufficient storage space.

**Software Requirements**

- Operating System: Windows.
- Programming Language: Java.
- Java Development Kit (JDK).
- IDE: Visual Studio Code.
- Database: MySQL.
- Database Tool: MySQL Workbench.
- Connectivity: MySQL Connector/J (JDBC).

### 5. TECHNOLOGIES AND CONCEPTS USED

**Java Programming:** Used to develop the complete application and implement reservation operations.

**Object-Oriented Programming:** Used to organise the application structure and its operations.

**JDBC:** Used to establish communication between the Java application and MySQL database.

**MySQL:** Used to store train, passenger and booking information.

**SQL:** Used to create tables, insert records, retrieve information and update database records.

**PreparedStatement:** Used to execute parameterised SQL queries.

**Exception Handling:** Used to handle database errors and invalid operations.

**Transaction Management:** Used to manage important booking and cancellation database operations.

### 6. MODULE DESCRIPTION

**6.1 View All Trains**

Displays the available train details, including train ID, train name, source, destination, departure time, arrival time, available seats and fare.

**6.2 Search Trains**

Allows users to search for trains based on their source and destination locations.

**6.3 Passenger Registration**

Allows new passengers to register by entering their name, age, gender and phone number. The system generates a unique passenger ID.

**6.4 Ticket Booking**

Allows registered passengers to book tickets by providing their passenger ID, train ID, journey date and required number of seats.

The system checks seat availability, calculates the total fare and stores the booking information in the database.

**6.5 Ticket Cancellation**

Allows passengers to cancel confirmed bookings using their booking ID. The system updates the booking status and restores the available seats.

**6.6 View Booking History**

Displays the booking details associated with a passenger, including booking ID, train ID, journey date, number of seats, total fare and booking status.

**6.7 Exit**

Allows users to safely exit the application.

### 7. DATABASE MANAGEMENT

The application uses a MySQL database named:

**train_reservation_system**

The database contains three main tables.

**trains**

Stores train information such as train ID, train name, source, destination, departure time, arrival time, total seats, available seats and fare.

**passengers**

Stores passenger details such as passenger ID, passenger name, age, gender and phone number.

**bookings**

Stores reservation details such as booking ID, passenger ID, train ID, journey date, number of seats, total fare and booking status.

The tables are connected using primary keys and foreign keys to maintain relationships between trains, passengers and bookings.

### 8. PROGRAM EXECUTION

The application follows a menu-driven approach.

1. The program establishes a connection with the MySQL database.
2. The main menu displays the available reservation operations.
3. Users can view all available trains.
4. Users can search for trains using source and destination.
5. New passengers can register by entering their personal details.
6. Registered passengers can book tickets using their passenger ID.
7. The system checks seat availability and calculates the total fare.
8. Passengers can cancel confirmed bookings.
9. Users can view their booking history.
10. The application exits when the user selects the exit option.

### 9. EXECUTION PROCEDURE

The project is developed using Visual Studio Code and MySQL Workbench.

**Step 1:** Install the Java Development Kit (JDK).

**Step 2:** Install MySQL Server and MySQL Workbench.

**Step 3:** Create the database named `train_reservation_system`.

**Step 4:** Create the required tables: `trains`, `passengers` and `bookings`.

**Step 5:** Insert sample train records into the trains table.

**Step 6:** Open the project folder in Visual Studio Code.

**Step 7:** Add the MySQL Connector/J library to the project.

**Step 8:** Configure the database connection details in `DBConnection.java`.

**Step 9:** Open the integrated terminal and compile the Java files.

`javac -cp ".;lib/mysql-connector-j-26.10.0.jar" DBConnection.java TrainTicketReservation.java`

**Step 10:** Execute the application.

`java -cp ".;lib/mysql-connector-j-26.10.0.jar" TrainTicketReservation`

**Step 11:** Select the required operations from the main menu.

### 10. TESTING

The following operations can be tested to verify the application:

- View all available trains.
- Search trains using valid source and destination locations.
- Search using unavailable routes.
- Register a new passenger.
- Enter invalid passenger details.
- Book tickets when sufficient seats are available.
- Attempt to book more seats than are available.
- Verify the total fare calculation.
- View passenger booking history.
- Cancel a confirmed booking.
- Verify the updated seat availability.
- Exit the application.

### 11. ADVANTAGES

- Simple and user-friendly menu-driven interface.
- Efficient passenger registration and ticket booking.
- Centralised database storage using MySQL.
- Automatic ticket fare calculation.
- Maintains available seat information.
- Supports booking cancellation.
- Maintains passenger booking history.
- Demonstrates practical Java, JDBC and SQL concepts.

### 12. FUTURE ENHANCEMENTS

- Development of a graphical user interface.
- Online payment integration.
- Improved passenger authentication.
- Automatic promotion of waitlisted bookings when seats become available.
- Ticket generation and PDF download.
- Email and SMS booking notifications.
- Advanced train search and filtering facilities.
- Improved administrative controls and reporting.

### 13. CONCLUSION

The Train Ticket Reservation System successfully demonstrates the development of a basic railway reservation application using Java, JDBC and MySQL.

The project provides practical experience in implementing train searches, passenger registration, ticket booking, cancellation and booking history management.

It also demonstrates the use of Object-Oriented Programming, SQL queries, database connectivity, PreparedStatement and transaction management.

This project helped develop practical knowledge of Java application development and relational database management.

---

**Project Title:** Train Ticket Reservation System

**Programming Language:** Java

**IDE:** Visual Studio Code

**Database:** MySQL

**Connectivity:** JDBC (MySQL Connector/J)

**Internship Duration:** 4 Weeks

**screenshots and  output:**    

**program running:**


