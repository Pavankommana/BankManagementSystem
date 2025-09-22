import java.util.*;

// Abstraction: Define bank operations in an interface
interface BankOperations {
    void deposit(String accountNumber, double amount);
    void withdraw(String accountNumber, double amount);
    Account getAccount(String accountNumber);
    void listAccounts();
}

// Encapsulation: Keep fields private, provide public methods
class Account {
    private String accountNumber;
    private String accountHolderName;
    protected double balance; // protected so child classes can use it
    protected List<String> transactionHistory;

    public Account(String accountNumber, String accountHolderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add(String.format("Account created with initial deposit: %.2f", initialDeposit));
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Polymorphism: Can be overridden by child classes
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add(String.format("Deposited: %.2f | New Balance: %.2f", amount, balance));
            System.out.printf("Deposit successful! New balance: %.2f\n", balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Polymorphism: Can be overridden by child classes
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add(String.format("Withdrawn: %.2f | Remaining Balance: %.2f", amount, balance));
            System.out.printf("Withdrawal successful! Remaining balance: %.2f\n", balance);
        } else {
            System.out.println("Invalid or insufficient funds for withdrawal.");
        }
    }

    public void showTransactionHistory() {
        System.out.println("\nTransaction History for " + accountHolderName + ":");
        for (String t : transactionHistory) {
            System.out.println(t);
        }
    }
}

// Inheritance: Specialized account types
class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolderName, double initialDeposit, double interestRate) {
        super(accountNumber, accountHolderName, initialDeposit);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount < 500) { // Minimum balance rule
            System.out.println("Cannot withdraw. Savings account must maintain minimum balance of 500.");
        } else {
            super.withdraw(amount);
        }
    }
}

class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolderName, double initialDeposit, double overdraftLimit) {
        super(accountNumber, accountHolderName, initialDeposit);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance + overdraftLimit) {
            System.out.println("Overdraft limit exceeded!");
        } else {
            balance -= amount;
            transactionHistory.add(String.format("Withdrawn : %.2f   Remaining Balance : %.2f",amount,balance));
            System.out.printf("Withdrawal successful! Remaining balance: %.2f\n", balance);
        }
    }
}

// Implements Abstraction through interface
class Bank implements BankOperations {
    private HashMap<String, Account> accounts = new HashMap<>();

    public boolean createSavingsAccount(String accountNumber, String accountHolderName, double initialDeposit, double interestRate) {
        if (accounts.containsKey(accountNumber)) return false;
        accounts.put(accountNumber, new SavingsAccount(accountNumber, accountHolderName, initialDeposit, interestRate));
        return true;
    }

    public boolean createCurrentAccount(String accountNumber, String accountHolderName, double initialDeposit, double overdraftLimit) {
        if (accounts.containsKey(accountNumber)) return false;
        accounts.put(accountNumber, new CurrentAccount(accountNumber, accountHolderName, initialDeposit, overdraftLimit));
        return true;
    }

    @Override
    public void deposit(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) acc.deposit(amount);
        else System.out.println("Account not found!");
    }

    @Override
    public void withdraw(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) acc.withdraw(amount);
        else System.out.println("Account not found!");
    }

    @Override
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    @Override
    public void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }
        System.out.println("\nAll Accounts:");
        for (Account acc : accounts.values()) {
            System.out.printf("Account Number: %s | Holder: %s | Balance: %.2f\n",
                    acc.getAccountNumber(), acc.getAccountHolderName(), acc.getBalance());
        }
    }
}

public class BankManagementSystem {
    private static Bank bank = new Bank();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Bank Management System =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. View Balance");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. View Transaction History");
            System.out.println("7. List All Accounts");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            int choice = getIntInput();

            switch (choice) {
                case 1 -> createSavingsAccount();
                case 2 -> createCurrentAccount();
                case 3 -> viewBalance();
                case 4 -> depositMoney();
                case 5 -> withdrawMoney();
                case 6 -> viewTransactionHistory();
                case 7 -> bank.listAccounts();
                case 8 -> {
                    System.out.println("Thank you for using the Bank Management System. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void createSavingsAccount() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter account holder name: ");
        String accountHolderName = scanner.nextLine();
        System.out.print("Enter initial deposit: ");
        double initialDeposit = getDoubleInput();
        System.out.print("Enter interest rate: ");
        double interestRate = getDoubleInput();

        if (bank.createSavingsAccount(accountNumber, accountHolderName, initialDeposit, interestRate)) {
            System.out.println("Savings Account created successfully!");
        } else {
            System.out.println("Account number already exists!");
        }
    }

    private static void createCurrentAccount() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter account holder name: ");
        String accountHolderName = scanner.nextLine();
        System.out.print("Enter initial deposit: ");
        double initialDeposit = getDoubleInput();
        System.out.print("Enter overdraft limit: ");
        double overdraftLimit = getDoubleInput();

        if (bank.createCurrentAccount(accountNumber, accountHolderName, initialDeposit, overdraftLimit)) {
            System.out.println("Current Account created successfully!");
        } else {
            System.out.println("Account number already exists!");
        }
    }

    private static void viewBalance() {
        Account acc = getAccountFromUser();
        if (acc != null) {
            System.out.printf("Account Holder: %s\nCurrent Balance: %.2f\n",
                    acc.getAccountHolderName(), acc.getBalance());
        }
    }

    private static void depositMoney() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter deposit amount: ");
        double amount = getDoubleInput();
        bank.deposit(accountNumber, amount);
    }

    private static void withdrawMoney() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter withdrawal amount: ");
        double amount = getDoubleInput();
        bank.withdraw(accountNumber, amount);
    }

    private static void viewTransactionHistory() {
        Account acc = getAccountFromUser();
        if (acc != null) {
            acc.showTransactionHistory();
        }
    }

    private static Account getAccountFromUser() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        Account acc = bank.getAccount(accountNumber);
        if (acc == null) System.out.println("Account not found!");
        return acc;
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }
}


