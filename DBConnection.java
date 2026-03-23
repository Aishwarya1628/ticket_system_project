import java.sql.*;

public class DBConnection {
    public static Connection getConnection() throws Exception {

        // Latest driver auto-loads, but keep for safety
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/ticket_system?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "Beinganu@1624";

        return DriverManager.getConnection(url, user, password);
    }
}