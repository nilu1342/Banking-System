import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        BankService bankService = new BankService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Welcome to Banking System ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    bankService.registerUser();
                    break;
                case 2:
                    User loggedUser = bankService.login();
                    if (loggedUser != null) {
                        boolean logout = false;
                        while (!logout) {
                            System.out.println("\n--- Banking Menu ---");
                            System.out.println("1. Deposit");
                            System.out.println("2. Withdraw");
                            System.out.println("3. Fund Transfer");
                            System.out.println("4. Account Statement");
                            System.out.println("5. Update Account Info");
                            System.out.println("6. Logout");
                            System.out.print("Enter choice: ");
                            int userChoice = scanner.nextInt();
                            scanner.nextLine();

                            switch (userChoice) {
                                case 1: bankService.deposit(loggedUser); break;
                                case 2: bankService.withdraw(loggedUser); break;
                                case 3: bankService.transfer(loggedUser); break;
                                case 4: bankService.showStatement(loggedUser); break;
                                case 5: bankService.updateAccountInfo(loggedUser); break;
                                case 6: logout = true; break;
                                default: System.out.println("Invalid choice!");
                            }
                        }
                    }
                    break;
                case 3:
                    System.out.println("Thank you for using Banking System!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
