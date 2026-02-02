import java.sql.Connection;
import java.sql.PreparedStatement;

public class RateMovie {
    public static void rateMovie(int movieId, int rating) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO ratings(movie_id, rating) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, movieId);
            ps.setInt(2, rating);

            ps.executeUpdate();
            System.out.println("Rating Saved ⭐");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}