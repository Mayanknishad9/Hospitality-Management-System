package Project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {

    // Add a new reservation
    public void addReservation(Reservation reservation) {
        try (Connection conn = DatabaseConnector.getConnection()) {
            String sql = "INSERT INTO Reservations (guest_id, room_id, check_in_date, check_out_date) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, reservation.getGuestId());
            stmt.setInt(2, reservation.getRoomId());
            stmt.setDate(3, reservation.getCheckInDate());
            stmt.setDate(4, reservation.getCheckOutDate());
            stmt.executeUpdate();
            System.out.println("✅ Reservation added successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Error adding reservation.");
            e.printStackTrace();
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
