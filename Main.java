public class Main {
    public static void main(String[] args) {

        AddMovie.addMovie("Interstellar", "Sci-Fi", "English");
        AddMovie.addMovie("Premam", "Romance", "Malayalam");

        ViewMovies.viewMovies();

        RateMovie.rateMovie(1, 5);
    }
}