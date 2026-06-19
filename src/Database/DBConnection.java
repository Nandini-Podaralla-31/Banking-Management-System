package Database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection {
    public static Connection getConnection(){

        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bankdb",
                    "root",
                    "YOUR_PASSWORD"
            );

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

}
