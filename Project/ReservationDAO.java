package Project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {

    // Add a new reservation
    public void addReservation(Reservation reservation) throws SQLException {
        Reservation.checkStay(reservation.getCheckInDate(), reservation.getCheckOutDate());

        try (Connection conn = DatabaseConnector.getConnection()) {
            conn.setAutoCommit(false); // closing without commit rolls back

            // Lock the room row so two bookings for it cannot pass the overlap check together
            PreparedStatement lock = conn.prepareStatement("SELECT room_id FROM Rooms WHERE room_id = ? FOR UPDATE");
            lock.setInt(1, reservation.getRoomId());
            lock.executeQuery();

            // Stays overlap if each starts before the other ends; same-day check-out/check-in is allowed
            PreparedStatement overlap = conn.prepareStatement(
                    "SELECT 1 FROM Reservations WHERE room_id = ? AND check_in_date < ? AND check_out_date > ?");
            overlap.setInt(1, reservation.getRoomId());
            overlap.setDate(2, reservation.getCheckOutDate());
            overlap.setDate(3, reservation.getCheckInDate());
            if (overlap.executeQuery().next()) {
                throw new SQLException("Room is already booked for those dates.");
            }

            String sql = "INSERT INTO Reservations (guest_id, room_id, check_in_date, check_out_date) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, reservation.getGuestId());
            stmt.setInt(2, reservation.getRoomId());
            stmt.setDate(3, reservation.getCheckInDate());
            stmt.setDate(4, reservation.getCheckOutDate());
            stmt.executeUpdate();
            conn.commit();
            System.out.println("✅ Reservation added successfully!");
        }
    }

    // View all reservations
    public List<Reservation> getAllReservations() {
        List<Reservation> reservations = new ArrayList<>();
        try (Connection conn = DatabaseConnector.getConnection()) {
            String sql = "SELECT * FROM Reservations";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Reservation res = new Reservation(
                        rs.getInt("reservation_id"),
                        rs.getInt("guest_id"),
                        rs.getInt("room_id"),
                        rs.getDate("check_in_date"),
                        rs.getDate("check_out_date")
                );
                reservations.add(res);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching reservations.");
            e.printStackTrace();
        }
        return reservations;
    }
}
