import dao.UserDao;
import model.FriendsModel;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final UserDao dao = new UserDao();
    public static void main(String[] args) throws Exception {

        while (true) {
            printMenu();
            int choice = getIntInput("Choose an Option: ");

            try{
                switch (choice) {
                    case 1 -> createUser();
                    case 2 -> updateFriendship();
                    case 3 -> deleteFriendship();
                    case 4 -> listUsers();
                    case 5 -> {
                        System.out.println("Exiting application...");
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid option.");

                }
            }catch(SQLException e){
                System.out.println("Invalid option."+e.getMessage());
            }

        }






    }

    private  static void printMenu() {
        System.out.println("\n===== USER CRUD MENU =====");
        System.out.println("1. Add Friend");
        System.out.println("2. Update Friend");
        System.out.println("3. Delete Friend");
        System.out.println("4. View All Friends");
        System.out.println("5. Exit");
    }

    private static void createUser() throws SQLException, ClassNotFoundException {
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Enter your age: ");
        int age = scanner.nextInt();

        dao.createFriends(new FriendsModel(name,age));
        System.out.println("Friendship extended");
    }
    private static void listUsers() throws SQLException {
        List<FriendsModel> users = dao.findAll();

        if (users.isEmpty()) {
            System.out.println("No Friends found.");
            return;
        }

        System.out.println("\n--- Friends ---");
        for (FriendsModel u : users) {
            System.out.println(u.getId() + " | " + u.getName() + " | " + u.getAge());
        }
    }

    private static void updateFriendship() throws SQLException, ClassNotFoundException {

    long id = getLongInput("Enter your ID to Update: ");

        System.out.println("Enter your new name: ");
        String newName = scanner.nextLine();
        System.out.println("Enter your new age: ");
        int newAge = scanner.nextInt();
        dao.editFriend(id,newName,newAge);
        System.out.println("Friendship Updated");
    }

    private static void deleteFriendship() throws SQLException, ClassNotFoundException {
    long id = getLongInput("Enter your ID to remove: ");

    dao.deleteFriends(id);
    }

    private static int getIntInput(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static long getLongInput(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }

            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

}
