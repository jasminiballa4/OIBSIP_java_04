// Class 5 — Entry point, handles login

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Demo users
        User[] users = {
            new User("student01", "pass123", "Jasmini Balla",  "jasmini@email.com"),
            new User("student02", "pass456", "Ravi Kumar",     "ravi@email.com"),
        };

        printBanner();

        int attempts = 0;
        while (attempts < 3) {
            System.out.print("  Enter User ID  : ");
            String userId = sc.nextLine().trim();

            System.out.print("  Enter Password : ");
            String password = sc.nextLine().trim();

            User found = null;
            for (User u : users) {
                if (u.getUserId().equals(userId) && u.validatePassword(password)) {
                    found = u;
                    break;
                }
            }

            if (found != null) {
                System.out.println("\n  Login successful! Welcome, " + found.getFullName() + ".\n");
                Session session = new Session(found, sc);
                session.showMenu();

                // After logout — ask to login again
                System.out.print("  Login with another account? (yes / no): ");
                String again = sc.nextLine().trim().toLowerCase();
                if (again.equals("yes")) {
                    attempts = 0;
                    System.out.println();
                    System.out.println("========== LOGIN ==========");
                    continue;
                } else {
                    System.out.println("  Thank you for using the Examination Portal!");
                    break;
                }
            } else {
                attempts++;
                System.out.println("  Invalid User ID or Password. " + (3 - attempts) + " attempt(s) left.\n");
            }
        }

        if (attempts >= 3) {
            System.out.println("  Too many failed attempts. Access denied.");
        }

        sc.close();
    }

    static void printBanner() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║          ONLINE EXAMINATION SYSTEM           ║");
        System.out.println("║       OIBSIP Java Internship - Task 4        ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  Demo Accounts:");
        System.out.println("  User ID: student01  |  Password: pass123");
        System.out.println("  User ID: student02  |  Password: pass456");
        System.out.println();
        System.out.println("========== LOGIN ==========");
    }
}
