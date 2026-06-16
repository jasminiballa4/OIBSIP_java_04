// Class 4 — Manages logged in session, profile update, and logout

import java.util.Scanner;

public class Session {

    private User    user;
    private Scanner sc;
    private boolean loggedIn;

    public Session(User user, Scanner sc) {
        this.user     = user;
        this.sc       = sc;
        this.loggedIn = true;
    }

    public boolean isLoggedIn() { return loggedIn; }

    // ── Main Menu ──────────────────────────────
    public void showMenu() {
        while (loggedIn) {
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║          EXAMINATION PORTAL          ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. View Profile                     ║");
            System.out.println("║  2. Update Profile / Password        ║");
            System.out.println("║  3. Start Exam                       ║");
            System.out.println("║  4. Logout                           ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("  Choose an option (1-4): ");

            String choice = sc.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1" -> viewProfile();
                case "2" -> updateProfile();
                case "3" -> startExam();
                case "4" -> logout();
                default  -> System.out.println("  Invalid option. Please enter 1, 2, 3 or 4.\n");
            }
        }
    }

    // ── View Profile ───────────────────────────
    private void viewProfile() {
        System.out.println("========== YOUR PROFILE ==========");
        user.printProfile();
        System.out.println("==================================\n");
    }

    // ── Update Profile ─────────────────────────
    private void updateProfile() {
        System.out.println("========== UPDATE PROFILE ==========");
        System.out.println("  (Press Enter to keep current value)");
        System.out.println();

        System.out.print("  New Full Name [" + user.getFullName() + "]: ");
        String newName = sc.nextLine().trim();
        if (!newName.isEmpty()) {
            user.setFullName(newName);
            System.out.println("  Full name updated.");
        }

        System.out.print("  New Email [" + user.getEmail() + "]: ");
        String newEmail = sc.nextLine().trim();
        if (!newEmail.isEmpty()) {
            user.setEmail(newEmail);
            System.out.println("  Email updated.");
        }

        System.out.print("  Change password? (yes / no): ");
        String changePass = sc.nextLine().trim().toLowerCase();
        if (changePass.equals("yes")) {
            System.out.print("  Enter current password: ");
            String current = sc.nextLine().trim();

            if (!user.validatePassword(current)) {
                System.out.println("  Wrong current password. Password not changed.\n");
            } else {
                System.out.print("  Enter new password: ");
                String newPass = sc.nextLine().trim();
                if (newPass.isEmpty()) {
                    System.out.println("  Password cannot be empty. Not changed.");
                } else {
                    user.setPassword(newPass);
                    System.out.println("  Password updated successfully.");
                }
            }
        }

        System.out.println("  Profile update complete!\n");
    }

    // ── Start Exam ─────────────────────────────
    private void startExam() {
        Exam exam = new Exam(sc);
        exam.startExam();
    }

    // ── Logout ─────────────────────────────────
    private void logout() {
        System.out.println("  Session closed. You have been logged out.");
        System.out.println("  Goodbye, " + user.getFullName() + "!\n");
        loggedIn = false;
    }
}
