package Project;

import javax.swing.*;
import java.awt.*;

public class DashboardGUI extends JFrame {

    public DashboardGUI() {
        setTitle("Hotel Reservation System");
        setSize(400, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Create panel for layout
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBackground(new Color(240, 248, 255));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Buttons
        JButton addHotelBtn = new JButton("Add Hotel");
        JButton addRoomBtn = new JButton("Add Room");
        JButton addGuestBtn = new JButton("Add Guest");
        JButton addReservationBtn = new JButton("Add Reservation");
        JButton retrieveDataBtn = new JButton("Retrieve Data");

        // Add action listeners
        addHotelBtn.addActionListener(e -> {
            new HotelGUI().setVisible(true);
        });

        addRoomBtn.addActionListener(e -> {
            new RoomGUI().setVisible(true);
        });

        addGuestBtn.addActionListener(e -> {
            new GuestGUI().setVisible(true);
        });

        addReservationBtn.addActionListener(e -> {
            new ReservationGUI().setVisible(true);
        });

        retrieveDataBtn.addActionListener(e -> {
            new RetrieveDataGUI().setVisible(true);
        });

        // Add buttons to panel
        panel.add(addHotelBtn);
        panel.add(addRoomBtn);
        panel.add(addGuestBtn);
        panel.add(addReservationBtn);
        panel.add(retrieveDataBtn);

        // Add panel to frame
        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DashboardGUI().setVisible(true);
        });
    }
}
