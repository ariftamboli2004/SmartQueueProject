import java.sql.*;

public class QueueService {

    // 🔹 Add Customer + Generate Token
    public static void addCustomer(String name, int priority) {
        try {
            Connection con = DBConnection.getConnection();

            // Get last token
            String query1 = "SELECT MAX(token_number) FROM customers";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query1);

            int token = 1;
            if (rs.next() && rs.getInt(1) != 0) {
                token = rs.getInt(1) + 1;
            }

            // Insert customer
            String query2 = "INSERT INTO customers (name, token_number, priority, status) VALUES (?, ?, ?, 'waiting')";
            PreparedStatement ps = con.prepareStatement(query2);
            ps.setString(1, name);
            ps.setInt(2, token);
            ps.setInt(3, priority);

            ps.executeUpdate();

            System.out.println("Customer added! Token number: " + token);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 Show Queue (Priority based)
    public static void showQueue() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM customers WHERE status='waiting' ORDER BY priority DESC, arrival_time ASC";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- Current Queue ---");

            while (rs.next()) {
                System.out.println(
                    "Token: " + rs.getInt("token_number") +
                    " | Name: " + rs.getString("name") +
                    " | Priority: " + rs.getInt("priority")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}