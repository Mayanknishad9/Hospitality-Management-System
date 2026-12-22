package Project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HotelGUI extends JFrame {

    private JTextField nameField, locationField, amenitiesField;
    private JTable hotelTable;
    private DefaultTableModel tableModel;
    private HotelDAO hotelDAO;

    public HotelGUI() {
        setTitle("Hotel Management");
        setSize(700, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        hotelDAO = new HotelDAO();

        // --- Input Panel ---
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Hotel"));

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Location:"));
        locationField = new JTextField();
        inputPanel.add(locationField);

        inputPanel.add(new JLabel("Amenities:"));
        amenitiesField = new JTextField();
        inputPanel.add(amenitiesField);

        JButton addButton = new JButton("Add Hotel");
        addButton.addActionListener(e -> addHotel());
        inputPanel.add(addButton);

        JButton refreshButton = new JButton("Refresh Table");
        refreshButton.addActionListener(e -> loadHotels());
        inputPanel.add(refreshButton);

        // --- Table ---
        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Location", "Amenities"}, 0);
        hotelTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(hotelTable);

        // --- Layout ---
        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);

        loadHotels();
    }

    private void addHotel() {
        String name = nameField.getText();
        String location = locationField.getText();
        String amenities = amenitiesField.getText();

        if (name.isEmpty() || location.isEmpty() || amenities.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Hotel hotel = new Hotel(name, location, amenities);
        try {
            hotelDAO.addHotel(hotel);
        } catch (java.sql.SQLException e) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        clearFields();
        loadHotels();
    }

    private void clearFields() {
        nameField.setText("");
        locationField.setText("");
        amenitiesField.setText("");
    }

    private void loadHotels() {
        tableModel.setRowCount(0); // clear table
        List<Hotel> hotels = hotelDAO.getAllHotels();
        for (Hotel h : hotels) {
            tableModel.addRow(new Object[]{h.getHotelId(), h.getName(), h.getLocation(), h.getAmenities()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HotelGUI().setVisible(true));
    }
}
