package Project;

public class TestHotelDAO {
    public static void main(String[] args) {
        HotelDAO hotelDAO = new HotelDAO();

        // Test hotel add
        Hotel h1 = new Hotel("Zostel Jaipur", "Pink City", "WiFi, AC, Rooftop");
        hotelDAO.addHotel(h1);

        // Test hotel view
        for (Hotel hotel : hotelDAO.getAllHotels()) {
            System.out.println(hotel.getHotelId() + " - " + hotel.getName() + " - " + hotel.getLocation());
        }
    }
}
