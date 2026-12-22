package Project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class GuestGUI extends JFrame {

    private JTextField nameField, emailField, phoneField;
    private JTable guestTable;
    private DefaultTableModel tableModel;
    private GuestDAO guestDAO;

    public GuestGUI() {
        setTitle("Guest Management");
        setSize(700, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        guestDAO = new GuestDAO();

        // --- Input Panel ---
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Guest"));

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        inputPanel.add(emailField);

        inputPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        inputPanel.add(phoneField);

        JButton addButton = new JButton("Add Guest");
        addButton.addActionListener(e -> addGuest());
        inputPanel.add(addButton);

        JButton refreshButton = new JButton("Refresh Table");
        refreshButton.addActionListener(e -> loadGuests());
        inputPanel.add(refreshButton);

        // --- Table ---
        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Email", "Phone"}, 0);
        guestTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(guestTable);

        // --- Layout ---
        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);

        loadGuests();
    }

    private void addGuest() {
        String name = nameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Guest guest = new Guest(name, email, phone);
        try {
            guestDAO.addGuest(guest);
        } catch (java.sql.SQLException e) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        clearFields();
        loadGuests();
    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
    }

    private void loadGuests() {
        tableModel.setRowCount(0);
        List<Guest> guests = guestDAO.getAllGuests();
        for (Guest g : guests) {
            tableModel.addRow(new Object[]{g.getGuestId(), g.getName(), g.getEmail(), g.getPhone()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GuestGUI().setVisible(true));
    }
}

