package Project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RoomGUI extends JFrame {

    private JComboBox<Integer> hotelIdCombo;
    private JTextField roomNumberField, typeField, priceField, statusField;
    private JTable roomTable;
    private DefaultTableModel tableModel;
    private RoomDAO roomDAO;
    private HotelDAO hotelDAO;

    public RoomGUI() {
        setTitle("Room Management");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        hotelDAO = new HotelDAO();
        roomDAO = new RoomDAO();

        // --- Input Panel ---
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Room"));

        inputPanel.add(new JLabel("Hotel ID:"));
        hotelIdCombo = new JComboBox<>();
        loadHotelIds(); // Load hotel IDs into dropdown
        inputPanel.add(hotelIdCombo);

        inputPanel.add(new JLabel("Room Number:"));
        roomNumberField = new JTextField();
        inputPanel.add(roomNumberField);

        inputPanel.add(new JLabel("Type (e.g., Deluxe):"));
        typeField = new JTextField();
        inputPanel.add(typeField);

        inputPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Status (Available/Booked):"));
        statusField = new JTextField("Available");
        inputPanel.add(statusField);

        JButton addBtn = new JButton("Add Room");
        addBtn.addActionListener(e -> addRoom());
        inputPanel.add(addBtn);

        JButton refreshBtn = new JButton("View Rooms");
        refreshBtn.addActionListener(e -> loadRooms());
        inputPanel.add(refreshBtn);

        // --- Table ---
        tableModel = new DefaultTableModel(new String[]{"Room ID", "Room No", "Type", "Price", "Status"}, 0);
        roomTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(roomTable);

        // --- Layout ---
        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);
    }

    private void loadHotelIds() {
        List<Hotel> hotels = hotelDAO.getAllHotels();
        for (Hotel h : hotels) {
            hotelIdCombo.addItem(h.getHotelId());
        }
    }

    private void addRoom() {
        if (hotelIdCombo.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Add a hotel first.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int hotelId = (int) hotelIdCombo.getSelectedItem();
            String roomNumber = roomNumberField.getText();
            String type = typeField.getText();
            double price = Double.parseDouble(priceField.getText());
            String status = statusField.getText();

            Room room = new Room(hotelId, roomNumber, type, price, status);
            roomDAO.addRoom(room);
            clearFields();
            loadRooms();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        roomNumberField.setText("");
        typeField.setText("");
        priceField.setText("");
        statusField.setText("Available");
    }

    private void loadRooms() {
        tableModel.setRowCount(0);
        if (hotelIdCombo.getSelectedItem() == null) {
            return;
        }
        int hotelId = (int) hotelIdCombo.getSelectedItem();
        List<Room> rooms = roomDAO.getRoomsByHotelId(hotelId);
        for (Room r : rooms) {
            tableModel.addRow(new Object[]{r.getRoomId(), r.getRoomNumber(), r.getType(), r.getPrice(), r.getStatus()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RoomGUI().setVisible(true));
    }
}
