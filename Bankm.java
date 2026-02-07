import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {
    private String username;
    private String password;
    private double balance;
    private ArrayList<String> history;

    public BankAccount(String username, String password) {
        this.username = username;
        this.password = password;
        this.balance = 0;
        this.history = new ArrayList<>();
        history.add("Account created with balance $0.0");
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            history.add("Deposited: $" + amount + " | New Balance: $" + balance);
            System.out.println("Deposited successfully!");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    public void withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
            history.add("Withdrew: $" + amount + " | New Balance: $" + balance);
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Invalid amount or insufficient balance.");
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: $" + balance);
    }

    public void showHistory() {
        System.out.println("Transaction History:");
        for(String record : history) {
            System.out.println(record);
        }
    }
}

public class Bankm {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===== WELCOME TO SMART BANK =====");
        
        System.out.print("Enter username to register: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        BankAccount account = new BankAccount(username, password);
        System.out.println("Account created successfully!\n");

        while(true) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter amount to deposit: $");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: $");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    account.checkBalance();
                    break;
                case 4:
                    account.showHistory();
                    break;
                case 5:
                    System.out.println("Thank you for using SMART BANK!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
