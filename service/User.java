// Represents one user in the system.
// The fields are private (encapsulation) so nothing outside this class
// can change them directly -- code has to go through the getters/setters,
// which lets us enforce rules like "email must look like an email".
public class User {
    private int userId;
    private String name;
    private String email;

    public User(int userId, String name, String email) throws InvalidEmailException {
        this.userId = userId;
        this.name = name;
        setEmail(email); // goes through validation instead of setting the field directly
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Business rule: an email must contain both "@" and "."
    public void setEmail(String email) throws InvalidEmailException {
        if (!email.contains("@") || !email.contains(".")) {
            throw new InvalidEmailException("Invalid email format.");
        }
        this.email = email;
    }

    @Override
    public String toString() {
        return "User #" + userId + " - " + name + " (" + email + ")";
    }
}