public class Ticket {

    private static int counter = 1001;

    private int ticketId;
    private User user;
    private Show show;
    private int seats;

    public Ticket(User user, Show show, int seats) {
        this.ticketId = counter++;
        this.user = user;
        this.show = show;
        this.seats = seats;
    }

    public int getTicketId() {
        return ticketId;
    }

    public User getUser() {
        return user;
    }

    public Show getShow() {
        return show;
    }

    public int getSeats() {
        return seats;
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId +
                " | Movie: " + show.getMovie().getMovieName() +
                " | Time: " + show.getShowTime() +
                " | Seats: " + seats +
                " | Booked By: " + user.getFullname();
    }
}
