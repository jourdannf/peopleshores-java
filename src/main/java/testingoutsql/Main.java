package testingoutsql;

import java.sql.*;

public class Main {
    public static void main(String[] args) {
        try (Connection db = connectDatabase()){
            System.out.println("Connected to database... ");
            PreparedStatement st = db.prepareStatement("SELECT * from pubs2.titles");
            ResultSet rs = st.executeQuery();]

            while(rs. next()) {
                System.out.println(rs.getString(1));
            }

            rs.close();
        }catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    public static Connection connectDatabase() throws SQLException {
        String url = "jdbc:postgresql://localhost/postgres";
        return Connection db = DriverManager.getConnection(url, "postgres", "postgres");
    }
}
