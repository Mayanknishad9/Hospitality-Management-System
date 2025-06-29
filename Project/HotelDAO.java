package Project;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HotelDAO {

    // Add a hotel
    public void addHotel(Hotel hotel) {
        try (Connection conn = DatabaseConnector.getConnection()) {
            String sql = "INSERT INTO Hotels (name, location, amenities) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, hotel.getName());
            stmt.setString(2, hotel.getLocation());
            stmt.setString(3, hotel.getAmenities());
            stmt.executeUpdate();
            System.out.println("✅ Hotel added successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Error adding hotel.");
            e.printStackTrace();
        }
    }

    // View all hotels
    public List<Hotel> getAllHotels() {
        List<Hotel> hotels = new ArrayList<>();
        try (Connection conn = DatabaseConnector.getConnection()) {
            String sql = "SELECT * FROM Hotels";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Hotel hotel = new Hotel(
                        rs.getInt("hotel_id"),
                        rs.getString("name"),
                        rs.getString("location"),
                        rs.getString("amenities")
                );
                hotels.add(hotel);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching hotels.");
            e.printStackTrace();
        }
        return hotels;
    }
}

