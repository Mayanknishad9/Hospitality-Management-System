package Project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GuestDAO {

    // Add a guest
    public void addGuest(Guest guest) {
        try (Connection conn = DatabaseConnector.getConnection()) {
            String sql = "INSERT INTO Guests (name, email, phone) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, guest.getName());
            stmt.setString(2, guest.getEmail());
            stmt.setString(3, guest.getPhone());
            stmt.executeUpdate();
            System.out.println("✅ Guest added successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Error adding guest.");
            e.printStackTrace();
        }
    }

    // Get all guests
    public List<Guest> getAllGuests() {
        List<Guest> guests = new ArrayList<>();
        try (Connection conn = DatabaseConnector.getConnection()) {
            String sql = "SELECT * FROM Guests";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Guest guest = new Guest(
                        rs.getInt("guest_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone")
                );
                guests.add(guest);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching guests.");
            e.printStackTrace();
        }
        return guests;
    }
}

