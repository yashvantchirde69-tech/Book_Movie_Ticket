import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {

    private List<Movie> movieList = new ArrayList<>();
    private List<Show> showList = new ArrayList<>();
    private List<Ticket> ticketList = new ArrayList<>();

    public BookingService() {

        Movie m1 = new Movie(1, "Pushpa 2", 180);
        Movie m2 = new Movie(2, "Shiddat", 150);
        Movie m3 = new Movie(3, "Sanam Teri Kasam", 160);
        Movie m4 = new Movie(4, "Sultan", 170);
        Movie m5 = new Movie(5, "Kabir Singh", 155);
        Movie m6 = new Movie(6, "Pathaan", 175);
        Movie m7 = new Movie(7, "Tiger 3", 165);
        Movie m8 = new Movie(8, "Aashiqui 2", 145);
        Movie m9 = new Movie(9, "War", 178);
        Movie m10 = new Movie(10, "Rockstar", 158);

        movieList.add(m1);
        movieList.add(m2);
        movieList.add(m3);
        movieList.add(m4);
        movieList.add(m5);
        movieList.add(m6);
        movieList.add(m7);
        movieList.add(m8);
        movieList.add(m9);
        movieList.add(m10);

        showList.add(new Show(101, m1, "10:00 AM", 100));
        showList.add(new Show(102, m2, "12:00 PM", 80));
        showList.add(new Show(103, m3, "2:00 PM", 90));
        showList.add(new Show(104, m4, "4:00 PM", 120));
        showList.add(new Show(105, m5, "6:00 PM", 100));
        showList.add(new Show(106, m6, "8:00 PM", 150));
        showList.add(new Show(107, m7, "9:00 PM", 110));
        showList.add(new Show(108, m8, "11:00 AM", 70));
        showList.add(new Show(109, m9, "3:00 PM", 130));
        showList.add(new Show(110, m10, "7:00 PM", 95));
    }

    public void listAllShows() {
        for (Show show : showList) {
            System.out.println(show);
        }
    }

    public Show getShowById(int id) {
        for (Show show : showList) {
            if (show.getShowId() == id) {
                return show;
            }
        }
        return null;
    }

    public Ticket bookTicket(User user, int showId, int seats) {

        Show show = getShowById(showId);

        if (show == null) {
            System.out.println("Show Not Found!");
            return null;
        }

        if (show.bookSeats(seats)) {
            Ticket ticket = new Ticket(user, show, seats);
            ticketList.add(ticket);
            System.out.println("Ticket Booked Successfully!");
            return ticket;
        } else {
            System.out.println("Not Enough Seats Available!");
            return null;
        }
    }

    public boolean cancelTicket(int ticketId, User user) {

        Iterator<Ticket> iterator = ticketList.iterator();

        while (iterator.hasNext()) {
            Ticket ticket = iterator.next();

            if (ticket.getTicketId() == ticketId &&
                    ticket.getUser().getUsername()
                            .equalsIgnoreCase(user.getUsername())) {

                ticket.getShow().cancelSeats(ticket.getSeats());
                iterator.remove();

                System.out.println("Ticket Cancelled Successfully!");
                return true;
            }
        }

        System.out.println("Ticket Not Found!");
        return false;
    }

    public List<Ticket> getTicketsByUser(User user) {

        List<Ticket> userTickets = new ArrayList<>();

        for (Ticket ticket : ticketList) {
            if (ticket.getUser().getUsername()
                    .equalsIgnoreCase(user.getUsername())) {
                userTickets.add(ticket);
            }
        }

        return userTickets;
    }
}
