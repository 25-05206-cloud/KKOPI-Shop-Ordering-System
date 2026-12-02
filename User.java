import java.util.Scanner;

// ABSTRACT BASE CLASS for staff accounts (Abstraction + Inheritance)
public abstract class User {

    private final String username;
    private final String password;   // private: only checked, never shown
    private final String role;

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public boolean checkPassword(String attempt) {
        return password.equals(attempt);
    }

    // Each role shows its own menu (Polymorphism)
    public abstract void showMenu(Scanner input, ShopManagement shop);
}
