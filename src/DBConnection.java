
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//TO MAKE THE CONNECTION WITH THE DATABASE

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/employee_management";

    private static final String USER = "root";

    //REPLACE THE "YOUR PASS" WITH YOUR ACTUAL PASSWORD OF YOUR DATABASE.

    private static final String PASSWORD = "sanjeevi@2008";

    public static Connection getConnection() {

        try {
            Connection con = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );


            return con;

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();

            return null;
        }
    }
}
