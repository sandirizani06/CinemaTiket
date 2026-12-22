
package cinematicket;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDatabase {

    private static final String URL =
            "jdbc:mariadb://localhost:3306/cinema_ticket";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {

        try {
            Connection connection = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            return connection;

        } catch (SQLException e) {

            System.out.println("Koneksi database gagal!");
            System.out.println("Pesan error: " + e.getMessage());

            return null;
        }
    }
}
