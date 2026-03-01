import java.util.List;
import java.util.Scanner;

public class MovieTicketApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        BookingService bookingService = new BookingService();

        while (true) {

            System.out.println("\n====== MOVIE TICKET BOOKING SYSTEM ======");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Username: ");
                    String rUser = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String rPass = sc.nextLine();

                    System.out.print("Enter Full Name: ");
                    String rName = sc.nextLine();

                    userService.register(rUser, rPass, rName);
                    break;

                case 2:
                    System.out.print("Enter Username: ");
                    String lUser = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String lPass = sc.nextLine();

                    if (userService.login(lUser, lPass)) {

                        while (userService.isLoggedIn()) {

                            System.out.println("\n---- USER MENU ----");
                            System.out.println("1. View Shows");
                            System.out.println("2. Book Ticket");
                            System.out.println("3. My Tickets");
                            System.out.println("4. Cancel Ticket");
                            System.out.println("5. Logout");
                            System.out.print("Choose option: ");

                            int userChoice = sc.nextInt();

                            switch (userChoice) {

                                case 1:
                                    bookingService.listAllShows();
                                    break;

                                case 2:
                                    System.out.print("Enter Show ID: ");
                                    int showId = sc.nextInt();

                                    System.out.print("Enter Seats: ");
                                    int seats = sc.nextInt();

                                    bookingService.bookTicket(
                                            userService.getCurrentUser(),
                                            showId,
                                            seats
                                    );
                                    break;

                                case 3:
                                    List<Ticket> tickets =
                                            bookingService.getTicketsByUser(
                                                    userService.getCurrentUser()
                                            );

                                    for (Ticket t : tickets) {
                                        System.out.println(t);
                                    }

                                    if (tickets.isEmpty()) {
                                        System.out.println("No Tickets Found.");
                                    }
                                    break;

                                case 4:
                                    System.out.print("Enter Ticket ID to Cancel: ");
                                    int ticketId = sc.nextInt();

                                    bookingService.cancelTicket(
                                            ticketId,
                                            userService.getCurrentUser()
                                    );
                                    break;

                                case 5:
                                    userService.logout();
                                    break;

                                default:
                                    System.out.println("Invalid Option!");
                            }
                        }
                    }
                    break;

                case 3:
                    System.out.println("Thank You! Visit Again 🎬");
                    System.exit(0);

                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
}
