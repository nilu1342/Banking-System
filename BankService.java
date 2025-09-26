import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankService {
    private List<User> users = new ArrayList<>();
    private int accountCounter = 100; 
    private Scanner scanner = new Scanner(System.in);

    // Register User
    public void registerUser() {
        System.out.println("Enter Name:");
        String name = scanner.nextLine();
        System.out.println("Enter Address:");
        String address = scanner.nextLine();
        System.out.println("Enter Phone Number:");
        String phone = scanner.nextLine();
        System.out.println("Enter Password:");
        String password = scanner.nextLine();
        System.out.println("Enter Initial Deposit:");
        double deposit = scanner.nextDouble();
        scanner.nextLine();

        String accountNumber = "ACC" + (++accountCounter);
        Account account = new Account(accountNumber, deposit);
        account.addTransaction(new Transaction("Initial Deposit", deposit, deposit));

        User user = new User("U" + accountCounter, name, address, phone, password, account);
        users.add(user);

        System.out.println("Registration Successful! Your Account Number is: " + accountNumber);
    }

    // Login
    public User login() {
        System.out.println("Enter Account Number:");
        String accNo = scanner.nextLine();
        System.out.println("Enter Password:");
        String password = scanner.nextLine();

        for (User user : users) {
            if (user.getAccount().getAccountNumber().equals(accNo) && user.getPassword().equals(password)) {
                System.out.println("Login Successful! Welcome " + user.getName());
                return user;
            }
        }
        System.out.println("Invalid Account Number or Password!");
        return null;
    }

    // Deposit
    public void deposit(User user) {
        System.out.println("Enter amount to deposit:");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        double newBalance = user.getAccount().getBalance() + amount;
        user.getAccount().setBalance(newBalance);
        user.getAccount().addTransaction(new Transaction("Deposit", amount, newBalance));
        System.out.println("Deposit Successful! New Balance: " + newBalance);
    }

    // Withdraw
    public void withdraw(User user) {
        System.out.println("Enter amount to withdraw:");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        if (user.getAccount().getBalance() >= amount) {
            double newBalance = user.getAccount().getBalance() - amount;
            user.getAccount().setBalance(newBalance);
            user.getAccount().addTransaction(new Transaction("Withdrawal", amount, newBalance));
            System.out.println("Withdrawal Successful! New Balance: " + newBalance);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Fund Transfer
    public void transfer(User sender) {
        System.out.println("Enter recipient Account Number:");
        String recAccNo = scanner.nextLine();
        User recipient = null;
        for (User u : users) {
            if (u.getAccount().getAccountNumber().equals(recAccNo)) {
                recipient = u;
                break;
            }
        }
        if (recipient == null) {
            System.out.println("Recipient not found!");
            return;
        }

        System.out.println("Enter amount to transfer:");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        if (sender.getAccount().getBalance() >= amount) {
            sender.getAccount().setBalance(sender.getAccount().getBalance() - amount);
            recipient.getAccount().setBalance(recipient.getAccount().getBalance() + amount);

            sender.getAccount().addTransaction(new Transaction("Transfer to " + recAccNo, amount, sender.getAccount().getBalance()));
            recipient.getAccount().addTransaction(new Transaction("Transfer from " + sender.getAccount().getAccountNumber(), amount, recipient.getAccount().getBalance()));

            System.out.println("Transfer Successful! Your New Balance: " + sender.getAccount().getBalance());
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Account Statement
    public void showStatement(User user) {
        System.out.println("Transaction History for Account: " + user.getAccount().getAccountNumber());
        System.out.println("Date | Type | Amount | Balance");
        for (Transaction t : user.getAccount().getTransactionHistory()) {
            System.out.println(t);
        }
    }

    // Update Account Info
    public void updateAccountInfo(User user) {
        System.out.println("Update Name:");
        user.setName(scanner.nextLine());
        System.out.println("Update Address:");
        user.setAddress(scanner.nextLine());
        System.out.println("Update Phone Number:");
        user.setPhoneNumber(scanner.nextLine());
        System.out.println("Account Info Updated Successfully!");
    }
}
