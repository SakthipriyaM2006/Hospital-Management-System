
package sample;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class HospitalSwingApp {

    private static final String URL =
        "jdbc:mysql://localhost:3306/hospital_db2";

    private static final String USER = "root";
    private static final String PASSWORD = "YOUR_MYSQL_PASSWORD";

    private static final String ADMIN_USERNAME = "YOUR_ADMIN_USERNAME";
    private static final String ADMIN_PASSWORD = "YOUR_ADMIN_PASSWORD";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> showLoginWindow());
    }

    private static void showLoginWindow() {
        JFrame loginFrame = new JFrame("Admin Login");
        loginFrame.setSize(300, 150);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setLayout(new GridLayout(3, 2));

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        JButton loginButton = new JButton("Login");

        loginFrame.add(userLabel);
        loginFrame.add(userField);
        loginFrame.add(passLabel);
        loginFrame.add(passField);
        loginFrame.add(new JLabel());
        loginFrame.add(loginButton);

        loginButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.equals(ADMIN_USERNAME)
                    && password.equals(ADMIN_PASSWORD)) {

                JOptionPane.showMessageDialog(
                    loginFrame, "Login successful!");

                loginFrame.dispose();
                showMainMenu();

            } else {
                JOptionPane.showMessageDialog(
                    loginFrame,
                    "Invalid username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        loginFrame.setLocationRelativeTo(null);
        loginFrame.setVisible(true);
    }

    private static void showMainMenu() {
        JFrame frame = new JFrame("Hospital Management System");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(8, 1));

        JButton addPatient = new JButton("Add Patient");
        JButton viewPatients = new JButton("View Patients");
        JButton addDoctor = new JButton("Add Doctor");
        JButton viewDoctors = new JButton("View Doctors");
        JButton bookAppointment = new JButton("Book Appointment");
        JButton viewAppointments = new JButton("View Appointments");
        JButton generateBill = new JButton("Generate Bill");
        JButton viewBills = new JButton("View Bills");

        frame.add(addPatient);
        frame.add(viewPatients);
        frame.add(addDoctor);
        frame.add(viewDoctors);
        frame.add(bookAppointment);
        frame.add(viewAppointments);
        frame.add(generateBill);
        frame.add(viewBills);

        addPatient.addActionListener(e -> addPatient());

        viewPatients.addActionListener(e ->
            showTable("Patients", "SELECT * FROM patients2"));

        addDoctor.addActionListener(e -> addDoctor());

        viewDoctors.addActionListener(e ->
            showTable("Doctors", "SELECT * FROM doctors2"));

        bookAppointment.addActionListener(e -> bookAppointment());

        viewAppointments.addActionListener(e ->
            showTable("Appointments", "SELECT * FROM appointments2"));

        generateBill.addActionListener(e -> generateBill());

        viewBills.addActionListener(e ->
            showTable("Bills", "SELECT * FROM billing2"));

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static void addPatient() {
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField genderField = new JTextField();
        JTextField addressField = new JTextField();

        Object[] fields = {
            "Name:", nameField,
            "Age:", ageField,
            "Gender:", genderField,
            "Address:", addressField
        };

        int option = JOptionPane.showConfirmDialog(
            null, fields, "Add Patient",
            JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = getConnection()) {

                String sql = "INSERT INTO patients2 "
                    + "(name, age, gender, address) "
                    + "VALUES (?, ?, ?, ?)";

                PreparedStatement stmt = conn.prepareStatement(sql);

                stmt.setString(1, nameField.getText());
                stmt.setInt(2, Integer.parseInt(ageField.getText()));
                stmt.setString(3, genderField.getText());
                stmt.setString(4, addressField.getText());

                stmt.executeUpdate();

                JOptionPane.showMessageDialog(
                    null, "Patient added successfully.");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    null, "Error: " + e.getMessage());
            }
        }
    }

    private static void addDoctor() {
        JTextField nameField = new JTextField();
        JTextField specializationField = new JTextField();
        JTextField phoneField = new JTextField();

        Object[] fields = {
            "Name:", nameField,
            "Specialization:", specializationField,
            "Phone:", phoneField
        };

        int option = JOptionPane.showConfirmDialog(
            null, fields, "Add Doctor",
            JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = getConnection()) {

                String sql = "INSERT INTO doctors2 "
                    + "(name, specialization, phone) "
                    + "VALUES (?, ?, ?)";

                PreparedStatement stmt = conn.prepareStatement(sql);

                stmt.setString(1, nameField.getText());
                stmt.setString(2, specializationField.getText());
                stmt.setString(3, phoneField.getText());

                stmt.executeUpdate();

                JOptionPane.showMessageDialog(
                    null, "Doctor added successfully.");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    null, "Error: " + e.getMessage());
            }
        }
    }

    private static void bookAppointment() {
        JTextField patientIdField = new JTextField();
        JTextField doctorIdField = new JTextField();
        JTextField dateField = new JTextField();

        Object[] fields = {
            "Patient ID:", patientIdField,
            "Doctor ID:", doctorIdField,
            "Appointment Date (YYYY-MM-DD):", dateField
        };

        int option = JOptionPane.showConfirmDialog(
            null, fields, "Book Appointment",
            JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = getConnection()) {

                String sql = "INSERT INTO appointments2 "
                    + "(patient_id, doctor_id, appointment_date) "
                    + "VALUES (?, ?, ?)";

                PreparedStatement stmt = conn.prepareStatement(sql);

                stmt.setInt(1, Integer.parseInt(patientIdField.getText()));
                stmt.setInt(2, Integer.parseInt(doctorIdField.getText()));
                stmt.setDate(3, Date.valueOf(dateField.getText()));

                stmt.executeUpdate();

                JOptionPane.showMessageDialog(
                    null, "Appointment booked successfully.");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    null, "Error: " + e.getMessage());
            }
        }
    }

    private static void generateBill() {
        JTextField appointmentIdField = new JTextField();
        JTextField amountField = new JTextField();
        JTextField dateField = new JTextField();

        Object[] fields = {
            "Appointment ID:", appointmentIdField,
            "Amount:", amountField,
            "Billing Date (YYYY-MM-DD):", dateField
        };

        int option = JOptionPane.showConfirmDialog(
            null, fields, "Generate Bill",
            JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = getConnection()) {

                String sql = "INSERT INTO billing2 "
                    + "(appointment_id, amount, billing_date) "
                    + "VALUES (?, ?, ?)";

                PreparedStatement stmt = conn.prepareStatement(sql);

                stmt.setInt(1, Integer.parseInt(appointmentIdField.getText()));
                stmt.setDouble(2, Double.parseDouble(amountField.getText()));
                stmt.setDate(3, Date.valueOf(dateField.getText()));

                stmt.executeUpdate();

                JOptionPane.showMessageDialog(
                    null, "Bill generated successfully.");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    null, "Error: " + e.getMessage());
            }
        }
    }

    private static void showTable(String title, String query) {
        JFrame frame = new JFrame("View " + title);
        frame.setSize(600, 400);

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement(
                 ResultSet.TYPE_SCROLL_INSENSITIVE,
                 ResultSet.CONCUR_READ_ONLY);
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            String[] columnNames = new String[columnCount];

            for (int i = 1; i <= columnCount; i++) {
                columnNames[i - 1] = metaData.getColumnName(i);
            }

            rs.last();
            int rowCount = rs.getRow();
            rs.beforeFirst();

            String[][] data = new String[rowCount][columnCount];

            int row = 0;

            while (rs.next()) {
                for (int col = 1; col <= columnCount; col++) {
                    data[row][col - 1] = rs.getString(col);
                }
                row++;
            }

            JTable table = new JTable(data, columnNames);
            JScrollPane scrollPane = new JScrollPane(table);

            frame.add(scrollPane);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                null, "Error: " + e.getMessage());
        }

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
