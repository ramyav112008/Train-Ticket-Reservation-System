import java.sql.*;
import java.util.Scanner;

public class TrainTicketReservation {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println("   TRAIN TICKET RESERVATION SYSTEM");
            System.out.println("==================================");
            System.out.println("1. View All Trains");
            System.out.println("2. Search Trains");
            System.out.println("3. Register Passenger");
            System.out.println("4. Book Ticket");
            System.out.println("5. Cancel Ticket");
            System.out.println("6. View Booking History");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewTrains();
                    break;

                case 2:
                    searchTrains();
                    break;

                case 3:
                    registerPassenger();
                    break;

                case 4:
                    bookTicket();
                    break;

                case 5:
                    cancelTicket();
                    break;

                case 6:
                    bookingHistory();
                    break;

                case 7:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }

    // 1. View all trains
    static void viewTrains() {

        String sql = "SELECT * FROM trains";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nAVAILABLE TRAINS");

            while (rs.next()) {
                System.out.println("\nTrain ID: " + rs.getInt("train_id"));
                System.out.println("Train: " + rs.getString("train_name"));
                System.out.println("From: " + rs.getString("source"));
                System.out.println("To: " + rs.getString("destination"));
                System.out.println("Departure: " + rs.getTime("departure_time"));
                System.out.println("Arrival: " + rs.getTime("arrival_time"));
                System.out.println("Available Seats: " + rs.getInt("available_seats"));
                System.out.println("Fare: Rs." + rs.getDouble("fare"));
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. Search trains
    static void searchTrains() {

        System.out.print("Enter source: ");
        String source = sc.nextLine();

        System.out.print("Enter destination: ");
        String destination = sc.nextLine();

        String sql = "SELECT * FROM trains WHERE source=? AND destination=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, source);
            ps.setString(2, destination);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("\nTrain ID: " + rs.getInt("train_id"));
                System.out.println("Train Name: " + rs.getString("train_name"));
                System.out.println("Departure: " + rs.getTime("departure_time"));
                System.out.println("Arrival: " + rs.getTime("arrival_time"));
                System.out.println("Available Seats: " + rs.getInt("available_seats"));
                System.out.println("Fare: Rs." + rs.getDouble("fare"));
            }

            if (!found) {
                System.out.println("No trains found for this route.");
            }

            rs.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. Register passenger
    static void registerPassenger() {

        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        if (name.isBlank() || age <= 0 || phone.isBlank()) {
            System.out.println("Please enter valid passenger details.");
            return;
        }

        String sql = "INSERT INTO passengers " +
                "(passenger_name, age, gender, phone) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, phone);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                System.out.println("Passenger registered successfully!");
                System.out.println("Passenger ID: " + rs.getInt(1));
            }

            rs.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. Book ticket
    static void bookTicket() {

        System.out.print("Enter passenger ID: ");
        int passengerId = sc.nextInt();

        System.out.print("Enter train ID: ");
        int trainId = sc.nextInt();

        System.out.print("Enter number of seats: ");
        int seats = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter journey date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        if (seats <= 0) {
            System.out.println("Invalid seat count.");
            return;
        }

        String checkPassenger = "SELECT passenger_id FROM passengers WHERE passenger_id=?";

        String checkTrain = "SELECT fare, available_seats FROM trains " +
                "WHERE train_id=? FOR UPDATE";

        String updateSeats = "UPDATE trains SET available_seats=? WHERE train_id=?";

        String insertBooking = "INSERT INTO bookings " +
                "(passenger_id, train_id, journey_date, seats_booked, " +
                "total_fare, booking_status) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                PreparedStatement passengerCheck =
                        con.prepareStatement(checkPassenger);

                passengerCheck.setInt(1, passengerId);
                ResultSet passengerRs = passengerCheck.executeQuery();

                if (!passengerRs.next()) {
                    System.out.println("Passenger not found!");
                    con.rollback();
                    return;
                }

                passengerRs.close();
                passengerCheck.close();

                PreparedStatement trainCheck =
                        con.prepareStatement(checkTrain);

                trainCheck.setInt(1, trainId);
                ResultSet trainRs = trainCheck.executeQuery();

                if (!trainRs.next()) {
                    System.out.println("Train not found!");
                    con.rollback();
                    return;
                }

                double fare = trainRs.getDouble("fare");
                int available = trainRs.getInt("available_seats");

                trainRs.close();
                trainCheck.close();

                String status;

                if (available >= seats) {

                    status = "CONFIRMED";

                    PreparedStatement update =
                            con.prepareStatement(updateSeats);

                    update.setInt(1, available - seats);
                    update.setInt(2, trainId);
                    update.executeUpdate();
                    update.close();

                } else {
                    status = "WAITLIST";
                }

                double totalFare = fare * seats;

                PreparedStatement ps =
                        con.prepareStatement(
                                insertBooking,
                                Statement.RETURN_GENERATED_KEYS);

                ps.setInt(1, passengerId);
                ps.setInt(2, trainId);
                ps.setDate(3, Date.valueOf(date));
                ps.setInt(4, seats);
                ps.setDouble(5, totalFare);
                ps.setString(6, status);

                ps.executeUpdate();

                ResultSet keys = ps.getGeneratedKeys();

                if (keys.next()) {
                    System.out.println("Booking ID: " + keys.getInt(1));
                }

                keys.close();
                ps.close();

                con.commit();

                System.out.println("Booking Status: " + status);
                System.out.println("Total Fare: Rs." + totalFare);

            } catch (Exception e) {
                con.rollback();
                System.out.println("Booking failed: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // 5. Cancel ticket
    static void cancelTicket() {

        System.out.print("Enter booking ID: ");
        int bookingId = sc.nextInt();

        String sql = "SELECT train_id, seats_booked, booking_status " +
                "FROM bookings WHERE booking_id=? FOR UPDATE";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, bookingId);

                ResultSet rs = ps.executeQuery();

                if (!rs.next()) {
                    System.out.println("Booking not found!");
                    con.rollback();
                    return;
                }

                int trainId = rs.getInt("train_id");
                int seats = rs.getInt("seats_booked");
                String status = rs.getString("booking_status");

                rs.close();
                ps.close();

                if (!status.equals("CONFIRMED")) {
                    System.out.println("This booking cannot be cancelled.");
                    con.rollback();
                    return;
                }

                PreparedStatement cancel = con.prepareStatement(
                        "UPDATE bookings SET booking_status='CANCELLED' " +
                        "WHERE booking_id=?");

                cancel.setInt(1, bookingId);
                cancel.executeUpdate();
                cancel.close();

                PreparedStatement update = con.prepareStatement(
                        "UPDATE trains SET available_seats = " +
                        "available_seats + ? WHERE train_id=?");

                update.setInt(1, seats);
                update.setInt(2, trainId);
                update.executeUpdate();
                update.close();

                con.commit();

                System.out.println("Ticket cancelled successfully!");

            } catch (Exception e) {
                con.rollback();
                System.out.println("Cancellation failed: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 6. Booking history
    static void bookingHistory() {

        System.out.print("Enter passenger ID: ");
        int passengerId = sc.nextInt();
        sc.nextLine();

        String sql = "SELECT b.booking_id, t.train_name, b.journey_date, " +
                "b.seats_booked, b.total_fare, b.booking_status " +
                "FROM bookings b JOIN trains t ON b.train_id=t.train_id " +
                "WHERE b.passenger_id=? ORDER BY b.booking_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, passengerId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("\nBooking ID: " + rs.getInt("booking_id"));
                System.out.println("Train: " + rs.getString("train_name"));
                System.out.println("Journey Date: " + rs.getDate("journey_date"));
                System.out.println("Seats: " + rs.getInt("seats_booked"));
                System.out.println("Fare: Rs." + rs.getDouble("total_fare"));
                System.out.println("Status: " + rs.getString("booking_status"));
            }

            if (!found) {
                System.out.println("No booking history found.");
            }

            rs.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
