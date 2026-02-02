import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddMovie {
    public static void addMovie(String name, String genre, String language) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO movies(name, genre, language, status) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, genre);
            ps.setString(3, language);
            ps.setString(4, "Not Watched");

            ps.executeUpdate();
            System.out.println("Movie Added ✅");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}