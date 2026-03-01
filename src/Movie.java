
public class Movie {

    private int movieId;
    private String movieName;
    private int duration; // in minutes

    public Movie(int movieId, String movieName, int duration) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.duration = duration;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    @Override
    public String toString() {
        return movieId + " | " + movieName + " | Duration: " + duration + " mins";
    }
}
