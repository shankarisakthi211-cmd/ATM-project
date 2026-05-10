import java.util.*;

class ATM {
    private double balance = 10000; // Initial balance
    private List<String> transactionHistory = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Deposit
    public void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: ₹" + amount);
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    // Withdraw
    public void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (amount <= balance && amount > 0) {
            balance -= amount;
            transactionHistory.add("Withdrawn: ₹" + amount);
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Transfer
    public void transfer() {
        System.out.print("Enter recipient account number: ");
        String acc = sc.next();

        System.out.print("Enter amount to transfer: ");
        double amount = sc.nextDouble();

        if (amount <= balance && amount > 0) {
            balance -= amount;
            transactionHistory.add("Transferred ₹" + amount + " to Account: " + acc);
            System.out.println("Transfer successful!");
        } else {
            System.out.println("Transfer failed!");
        }
    }

    // Transaction History
    public void showTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("Transaction History:");
            for (String t : transactionHistory) {
                System.out.println(t);
            }
        }
    }

    // Menu
    public void menu() {
        int choice;
        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Quit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showTransactionHistory();
                    break;
                case 2:
                    withdraw();
                    break;
                case 3:
                    deposit();
                    break;
                case 4:
                    transfer();
                    break;
                case 5:
                    System.out.println("Current Balance: ₹" + balance);
                    break;
                case 6:
                    System.out.println("Thank you! Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Simple login (fake authentication)
        System.out.print("Enter User ID: ");
        String user = sc.next();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (user.equals("admin") && pin == 1234) {
            System.out.println("Login Successful!\n");
            ATM atm = new ATM();
            atm.menu();
        } else {
            System.out.println("Invalid credentials!");
        }
    }
}