import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            // 🔥 Force load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/queue_db",
                "root",
                "Arif@2004"  
            );
            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}