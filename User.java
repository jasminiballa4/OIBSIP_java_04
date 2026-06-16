// Class 1 — Stores user profile and password

public class User {

    private String userId;
    private String password;
    private String fullName;
    private String email;

    public User(String userId, String password, String fullName, String email) {
        this.userId   = userId;
        this.password = password;
        this.fullName = fullName;
        this.email    = email;
    }

    public String getUserId()   { return userId; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public String getEmail()    { return email; }

    public void setPassword(String newPassword) { this.password = newPassword; }
    public void setFullName(String newName)     { this.fullName = newName; }
    public void setEmail(String newEmail)       { this.email    = newEmail; }

    public boolean validatePassword(String entered) {
        return this.password.equals(entered);
    }

    public void printProfile() {
        System.out.println("  User ID   : " + userId);
        System.out.println("  Full Name : " + fullName);
        System.out.println("  Email     : " + email);
        System.out.println("  Password  : " + "*".repeat(password.length()));
    }
}
