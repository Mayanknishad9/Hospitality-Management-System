package Project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RetrieveDataGUI extends JFrame {

    private JTable dataTable;
    private DefaultTableModel tableModel;
    private HotelDAO hotelDAO;
    private RoomDAO roomDAO;
    private GuestDAO guestDAO;
    private ReservationDAO reservationDAO;

    public RetrieveDataGUI() {
        setTitle("View All Data");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        hotelDAO = new HotelDAO();
        roomDAO = new RoomDAO();
        guestDAO = new GuestDAO();
        reservationDAO = new ReservationDAO();

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Select Data to View"));

        JButton viewHotelsBtn = new JButton("Hotels");
        JButton viewRoomsBtn = new JButton("Rooms");
        JButton viewGuestsBtn = new JButton("Guests");
        JButton viewReservationsBtn = new JButton("Reservations");

        buttonPanel.add(viewHotelsBtn);
        buttonPanel.add(viewRoomsBtn);
        buttonPanel.add(viewGuestsBtn);
        buttonPanel.add(viewReservationsBtn);

        // Table setup
        tableModel = new DefaultTableModel();
        dataTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(dataTable);

        // Layout
        setLayout(new BorderLayout(10, 10));
        add(buttonPanel, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);

        // Button actions
        viewHotelsBtn.addActionListener(e -> loadHotels());
        viewRoomsBtn.addActionListener(e -> loadRooms());
        viewGuestsBtn.addActionListener(e -> loadGuests());
        viewReservationsBtn.addActionListener(e -> loadReservations());
    }

    private void loadHotels() {
        tableModel.setRowCount(0);
        tableModel.setColumnIdentifiers(new String[]{"Hotel ID", "Name", "Location", "Amenities"});
        for (Hotel h : hotelDAO.getAllHotels()) {
            tableModel.addRow(new Object[]{h.getHotelId(), h.getName(), h.getLocation(), h.getAmenities()});
        }
    }

    private void loadRooms() {
        tableModel.setRowCount(0);
        tableModel.setColumnIdentifiers(new String[]{"Room ID", "Hotel ID", "Room No", "Type", "Price", "Status"});
        for (Hotel h : hotelDAO.getAllHotels()) {
            for (Room r : roomDAO.getRoomsByHotelId(h.getHotelId())) {
                tableModel.addRow(new Object[]{r.getRoomId(), r.getHotelId(), r.getRoomNumber(), r.getType(), r.getPrice(), r.getStatus()});
            }
        }
    }

    private void loadGuests() {
        tableModel.setRowCount(0);
        tableModel.setColumnIdentifiers(new String[]{"Guest ID", "Name", "Email", "Phone"});
        for (Guest g : guestDAO.getAllGuests()) {
            tableModel.addRow(new Object[]{g.getGuestId(), g.getName(), g.getEmail(), g.getPhone()});
        }
    }

    private void loadReservations() {
        tableModel.setRowCount(0);
        tableModel.setColumnIdentifiers(new String[]{"Reservation ID", "Guest ID", "Room ID", "Check-In", "Check-Out"});
        for (Reservation r : reservationDAO.getAllReservations()) {
            tableModel.addRow(new Object[]{r.getReservationId(), r.getGuestId(), r.getRoomId(), r.getCheckInDate(), r.getCheckOutDate()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RetrieveDataGUI().setVisible(true));
    }
}
