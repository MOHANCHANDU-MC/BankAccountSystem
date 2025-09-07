import java.util.Scanner;

// Abstract Class (Abstraction)
abstract class BankAccount {
    private String accountNumber;   // Encapsulation
    private String accountHolder;
    protected double balance;       // Accessible by subclasses

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposited: " + amount);
        } else {
            System.out.println("❌ Invalid deposit amount.");
        }
    }

    // Abstract method
    public abstract void withdraw(double amount);

    // Display account details
    public void displayDetails() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

// SavingsAccount Class (Inheritance + Polymorphism)
class SavingsAccount extends BankAccount {
    private double withdrawalLimit = 20000;

    public SavingsAccount(String accNo, String holder, double balance) {
        super(accNo, holder, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance && amount <= withdrawalLimit) {
            balance -= amount;
            System.out.println("✅ Withdrawn: " + amount);
        } else {
            System.out.println("❌ Withdrawal failed! Check balance or withdrawal limit.");
        }
    }
}

// CurrentAccount Class (Inheritance + Polymorphism)
class CurrentAccount extends BankAccount {
    private double overdraftLimit = 5000;

    public CurrentAccount(String accNo, String holder, double balance) {
        super(accNo, holder, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance + overdraftLimit) >= amount) {
            balance -= amount;
            System.out.println("✅ Withdrawn: " + amount);
        } else {
            System.out.println("❌ Withdrawal failed! Exceeds overdraft limit.");
        }
    }
}

// Main Class (Menu Driven System)
public class BankAccountSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create accounts
        SavingsAccount sa = new SavingsAccount("SA123", "Mohan", 50000);
        CurrentAccount ca = new CurrentAccount("CA456", "Chandu", 20000);

        BankAccount account = null;

        // Select account type
        System.out.println("🏦 Welcome to Bank System");
        System.out.println("Choose Account Type: ");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            account = sa;
        } else if (choice == 2) {
            account = ca;
        } else {
            System.out.println("❌ Invalid choice! Exiting...");
            System.exit(0);
        }

        int option;
        do {
            // Menu
            System.out.println("\n===== MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Account Details");
            System.out.println("5. Exit");
            System.out.print("Enter option: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;

                case 3:
                    System.out.println("💰 Current Balance: " + account.getBalance());
                    break;

                case 4:
                    account.displayDetails();
                    break;

                case 5:
                    System.out.println("👋 Thank you for using the Bank System!");
                    break;

                default:
                    System.out.println("❌ Invalid option. Try again!");
            }
        } while (option != 5);

        sc.close();
    }
}
