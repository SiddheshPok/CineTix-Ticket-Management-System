package MovieTicketBookingSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Database {

    private String user = "root";
    private String password = "Siddhesh@000";   // your MySQL password
    private String url =
            "jdbc:mysql://127.0.0.1:3306/movie_ticket_booking_system";

    private Connection connection;
    private Statement statement;

    public Database() {

        try {
            // ✅ Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ Create Connection
            connection =
                    DriverManager.getConnection(url, user, password);

            // ✅ Create Statement
            statement =
                    connection.createStatement(
                            java.sql.ResultSet.TYPE_SCROLL_INSENSITIVE,
                            java.sql.ResultSet.CONCUR_READ_ONLY
                    );

            System.out.println("Database Connected ✅");

        } catch (Exception e) {

            System.out.println("Database Connection Failed ❌");
            e.printStackTrace();
        }
    }

    public Statement getStatement() {

        if (statement == null) {
            throw new RuntimeException(
                    "Statement is null — DB not connected");
        }

        return statement;
    }
}
