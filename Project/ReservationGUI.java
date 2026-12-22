package Project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class ReservationGUI extends JFrame {

    private JComboBox<Integer> guestIdCombo, roomIdCombo;
    private JTextField checkInField, checkOutField;
    private JTable reservationTable;
    private DefaultTableModel tableModel;
    private GuestDAO guestDAO;
    private RoomDAO roomDAO;
    private ReservationDAO reservationDAO;

    public ReservationGUI() {
        setTitle("Reservation Management");
        setSize(750, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        guestDAO = new GuestDAO();
        roomDAO = new RoomDAO();
        reservationDAO = new ReservationDAO();

        // --- Input Panel ---
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Make Reservation"));

        inputPanel.add(new JLabel("Guest ID:"));
        guestIdCombo = new JComboBox<>();
        loadGuestIds();
        inputPanel.add(guestIdCombo);

        inputPanel.add(new JLabel("Room ID:"));
        roomIdCombo = new JComboBox<>();
        loadRoomIds();
        inputPanel.add(roomIdCombo);

        inputPanel.add(new JLabel("Check-In Date (YYYY-MM-DD):"));
        checkInField = new JTextField();
        inputPanel.add(checkInField);

        inputPanel.add(new JLabel("Check-Out Date (YYYY-MM-DD):"));
        checkOutField = new JTextField();
        inputPanel.add(checkOutField);

        JButton bookBtn = new JButton("Book Room");
        bookBtn.addActionListener(e -> makeReservation());
        inputPanel.add(bookBtn);

        JButton refreshBtn = new JButton("View Reservations");
        refreshBtn.addActionListener(e -> loadReservations());
        inputPanel.add(refreshBtn);

        // --- Table ---
        tableModel = new DefaultTableModel(new String[]{"ID", "Guest", "Room", "Check-In", "Check-Out"}, 0);
        reservationTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(reservationTable);

        // --- Layout ---
        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);

        loadReservations();
    }

    private void loadGuestIds() {
        List<Guest> guests = guestDAO.getAllGuests();
        for (Guest g : guests) {
            guestIdCombo.addItem(g.getGuestId());
        }
    }

    private void loadRoomIds() {
        for (Hotel h : new HotelDAO().getAllHotels()) {
            for (Room r : roomDAO.getRoomsByHotelId(h.getHotelId())) {
                roomIdCombo.addItem(r.getRoomId());
            }
        }
    }

    private void makeReservation() {
        if (guestIdCombo.getSelectedItem() == null || roomIdCombo.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Add a guest and a room first.", "Booking Failed", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int guestId = (int) guestIdCombo.getSelectedItem();
            int roomId = (int) roomIdCombo.getSelectedItem();
            Date checkIn = Reservation.parseDate(checkInField.getText());
            Date checkOut = Reservation.parseDate(checkOutField.getText());

            Reservation res = new Reservation(guestId, roomId, checkIn, checkOut);
            reservationDAO.addReservation(res);
            JOptionPane.showMessageDialog(this, "✅ Reservation successful!");
            loadReservations();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + e.getMessage(), "Booking Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadReservations() {
        tableModel.setRowCount(0);
        List<Reservation> resList = reservationDAO.getAllReservations();
        for (Reservation r : resList) {
            tableModel.addRow(new Object[]{
                    r.getReservationId(),
                    r.getGuestId(),
                    r.getRoomId(),
                    r.getCheckInDate(),
                    r.getCheckOutDate()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ReservationGUI().setVisible(true));
    }
}
