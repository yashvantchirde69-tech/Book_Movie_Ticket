import java.util.ArrayList;
import java.util.List;

public class UserService {

    private List<User> users = new ArrayList<>();
    private User currentUser;

    public boolean register(String username, String password, String fullname) {

        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                System.out.println("Username already exists!");
                return false;
            }
        }

        users.add(new User(username, password, fullname));
        System.out.println("Registration Successful!");
        return true;
    }

    public boolean login(String username, String password) {

        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)
                    && user.getPassword().equals(password)) {

                currentUser = user;
                System.out.println("Login Successful!");
                return true;
            }
        }

        System.out.println("Invalid Credentials!");
        return false;
    }

    public void logout() {
        currentUser = null;
        System.out.println("Logged Out!");
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
