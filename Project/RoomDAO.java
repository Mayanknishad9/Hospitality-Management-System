package Project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomDAO {

    // Add a room
    public void addRoom(Room room) {
        try (Connection conn = DatabaseConnector.getConnection()) {
            String sql = "INSERT INTO Rooms (hotel_id, room_number, type, price, status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, room.getHotelId());
            stmt.setString(2, room.getRoomNumber());
            stmt.setString(3, room.getType());
            stmt.setDouble(4, room.getPrice());
            stmt.setString(5, room.getStatus());
            stmt.executeUpdate();
            System.out.println("✅ Room added successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Error adding room.");
            e.printStackTrace();
        }
    }

    // Get all rooms of a specific hotel
    public List<Room> getRoomsByHotelId(int hotelId) {
        List<Room> rooms = new ArrayList<>();
        try (Connection conn = DatabaseConnector.getConnection()) {
            String sql = "SELECT * FROM Rooms WHERE hotel_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, hotelId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Room room = new Room(
                        rs.getInt("room_id"),
                        rs.getInt("hotel_id"),
                        rs.getString("room_number"),
                        rs.getString("type"),
                        rs.getDouble("price"),
                        rs.getString("status")
                );
                rooms.add(room);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching rooms.");
            e.printStackTrace();
        }
        return rooms;
    }
}

