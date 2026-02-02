import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewMovies {
    public static void viewMovies() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM movies");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("movie_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("genre") + " | " +
                    rs.getString("language") + " | " +
                    rs.getString("status")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}