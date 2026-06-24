import java.io.Serializable;
import java.time.LocalDateTime;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private final UserIdentifier identifier;
    private final String password;
    private final LocalDateTime registrationDate;

    private transient boolean isLoggedIn;

    public User(UserIdentifier identifier, String password, LocalDateTime registrationDate) {
        this.identifier = identifier;
        this.password = password;
        this.registrationDate = registrationDate;
        this.isLoggedIn = false;
    }

    public UserIdentifier getIdentifier() { return identifier; }
    public String getPassword() { return password; }
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public boolean isLoggedIn() { return isLoggedIn; }

    public void setLoggedIn(boolean loggedIn) { this.isLoggedIn = loggedIn; }

    @Override
    public String toString() {
        return "User{" + identifier +
                ", registered=" + registrationDate.toLocalDate() +
                ", loggedIn=" + isLoggedIn + "}";
    }
}