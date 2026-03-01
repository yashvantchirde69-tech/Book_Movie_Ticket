public class Show {

    private int showId;
    private Movie movie;
    private String showTime;
    private int totalSeats;
    private int availableSeats;

    public Show(int showId, Movie movie, String showTime, int totalSeats) {
        this.showId = showId;
        this.movie = movie;
        this.showTime = showTime;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    public int getShowId() {
        return showId;
    }

    public Movie getMovie() {
        return movie;
    }

    public String getShowTime() {
        return showTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public boolean bookSeats(int seats) {
        if (seats <= availableSeats) {
            availableSeats -= seats;
            return true;
        }
        return false;
    }

    public void cancelSeats(int seats) {
        availableSeats += seats;
        if (availableSeats > totalSeats) {
            availableSeats = totalSeats;
        }
    }

    @Override
    public String toString() {
        return showId + " | " + movie.getMovieName() +
                " | Time: " + showTime +
                " | Available Seats: " + availableSeats;
    }
}
