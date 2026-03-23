import java.awt.*;
import java.sql.*;
import javax.swing.*;


public class TicketGUI extends JFrame {

    JTextField usernameField, ticketIdField, seatsField;
    JPasswordField passwordField;
    JTextArea outputArea;
    

    int userId = -1;

    public TicketGUI() {
        setTitle("Ticket Booking System");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        
        // Username
        add(new JLabel("Username:"));
        usernameField = new JTextField(15);
        add(usernameField);

        // Password
        add(new JLabel("Password:"));
        passwordField = new JPasswordField(15);
        add(passwordField);

        // Buttons
        JButton registerBtn = new JButton("Register");
        JButton loginBtn = new JButton("Login");
        JButton viewBtn = new JButton("View Tickets");

        add(registerBtn);
        add(loginBtn);
        add(viewBtn);

        // Booking inputs
        add(new JLabel("Ticket ID:"));
        ticketIdField = new JTextField(5);
        add(ticketIdField);

        add(new JLabel("Seats:"));
        seatsField = new JTextField(5);
        add(seatsField);

        JButton bookBtn = new JButton("Book Ticket");
        add(bookBtn);

        // Output
        outputArea = new JTextArea(15, 40);
        add(new JScrollPane(outputArea));

        // 🔘 REGISTER
        registerBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();
                String q = "INSERT INTO users(username,password) VALUES (?,?)";

                PreparedStatement ps = con.prepareStatement(q);
                ps.setString(1, usernameField.getText());
                ps.setString(2, new String(passwordField.getPassword()));

                ps.executeUpdate();
                outputArea.setText("User Registered!");
            } catch (Exception ex) {
                outputArea.setText("Registration Error");
            }
        });

        // 🔘 LOGIN
        loginBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();
                String q = "SELECT user_id FROM users WHERE username=? AND password=?";

                PreparedStatement ps = con.prepareStatement(q);
                ps.setString(1, usernameField.getText());
                ps.setString(2, new String(passwordField.getPassword()));

                ResultSet rs = ps.executeQuery();

                if(rs.next()) {
                    userId = rs.getInt("user_id");
                    outputArea.setText("Login Successful! UserID: " + userId);
                } else {
                    outputArea.setText("Invalid Login");
                }

            } catch (Exception ex) {
                outputArea.setText("Login Error");
            }
        });

        // 🔘 VIEW TICKETS
        viewBtn.addActionListener(e -> {
            try {
                outputArea.setText("");

                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM tickets");

                while(rs.next()) {
                    outputArea.append(
                        "ID: " + rs.getInt("ticket_id") +
                        " | " + rs.getString("event_name") +
                        " | Seats: " + rs.getInt("available_seats") +
                        " | ₹" + rs.getDouble("price") + "\n"
                    );
                }

            } catch (Exception ex) {
                outputArea.setText("Error loading tickets");
            }
        });

        // 🔘 BOOK TICKET
        bookBtn.addActionListener(e -> {
            try {
                if(userId == -1) {
                    outputArea.setText("Please login first!");
                    return;
                }

                int tid = Integer.parseInt(ticketIdField.getText());
                int seats = Integer.parseInt(seatsField.getText());

                Connection con = DBConnection.getConnection();

                // check seats
                PreparedStatement check = con.prepareStatement(
                    "SELECT available_seats FROM tickets WHERE ticket_id=?"
                );
                check.setInt(1, tid);
                ResultSet rs = check.executeQuery();

                if(rs.next()) {
                    int available = rs.getInt("available_seats");

                    if(available >= seats) {

                        // insert booking
                        PreparedStatement book = con.prepareStatement(
                            "INSERT INTO bookings(user_id,ticket_id,seats_booked) VALUES (?,?,?)"
                        );
                        book.setInt(1, userId);
                        book.setInt(2, tid);
                        book.setInt(3, seats);
                        book.executeUpdate();

                        // update seats
                        PreparedStatement update = con.prepareStatement(
                            "UPDATE tickets SET available_seats=available_seats-? WHERE ticket_id=?"
                        );
                        update.setInt(1, seats);
                        update.setInt(2, tid);
                        update.executeUpdate();

                        outputArea.setText("Booking Successful!");
                    } else {
                        outputArea.setText("Not enough seats!");
                    }
                }

            } catch (Exception ex) {
                outputArea.setText("Booking Error");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicketGUI());
    }
}