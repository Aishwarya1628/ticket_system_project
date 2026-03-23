import java.sql.*;

public class TicketService {
    public void viewTickets() {
    try {
        Connection con = DBConnection.getConnection();
        String query = "SELECT * FROM tickets";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\n--- AVAILABLE TICKETS ---");

        while (rs.next()) {
            int id = rs.getInt("ticket_id");
            String name = rs.getString("event_name");
            int seats = rs.getInt("available_seats");
            double price = rs.getDouble("price");

            System.out.println("ID: " + id +
                    " | Event: " + name +
                    " | Seats: " + seats +
                    " | Price: ₹" + price);
        }

        con.close();

    } catch (Exception e) {
        System.out.println("Error loading tickets");
        e.printStackTrace();
    }
}
}