
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] usernames = {"Indiana", "Han", "Aragorn"};
        String[] passwords = {"Jones", "Solo", "Elessar"};
        Scanner scanner = new Scanner(System.in);

        int attemptsLeft = 3;
        boolean loggedIn = false;

        while (attemptsLeft > 0 && !loggedIn) {
            System.out.print("Enter username: ");
            String inputUser = scanner.nextLine();

            int userIndex = findUserIndex(usernames, inputUser);

            if (userIndex != -1) {
                System.out.print("Enter password: ");
                String inputPass = scanner.nextLine();

                if (passwords[userIndex].equals(inputPass)) {
                    System.out.println("Welcome, " + inputUser + "!");
                    loggedIn = true;
                } else {
                    attemptsLeft--;
                    System.out.println("Incorrect password. Attempts left: " + attemptsLeft);
                }
            } else {
                attemptsLeft--;
                System.out.println("Username not found. Attempts left: " + attemptsLeft);
            }
        }

        if (!loggedIn) {
            System.out.println("Account locked. Too many failed attempts.");
        }
        scanner.close();
    }

    private static int findUserIndex(String[] usernames, String username) {
        for (int i = 0; i < usernames.length; i++) {
            if (usernames[i].equals(username)) {
                return i;
            }
        }
        return -1;
    }
}
