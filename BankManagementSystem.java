1import java.util.*;

class Account {
     private String accountNumber;
    private String accountHolderName;
    private double balance;
    private List<String> transactionHistory;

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

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add(String.format("Deposited: %.2f | New Balance: %.2f", amount, balance));
            System.out.printf("Deposit successful! New balance: %.2f\n", balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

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

class Bank {
    private HashMap<String, Account> accounts = new HashMap<>();

    public boolean createAccount(String accountNumber, String accountHolderName, double initialDeposit) {
        if (accounts.containsKey(accountNumber)) return false;
        accounts.put(accountNumber, new Account(accountNumber, accountHolderName, initialDeposit));
        return true;
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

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
            System.out.println("1. Create Account");
            System.out.println("2. View Balance");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. View Transaction History");
            System.out.println("6. List All Accounts");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = getIntInput();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> viewBalance();
                case 3 -> depositMoney();
                case 4 -> withdrawMoney();
                case 5 -> viewTransactionHistory();
                case 6 -> bank.listAccounts();
                case 7 -> {
                    System.out.println("Thank you for using the Bank Management System. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void createAccount() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        System.out.print("Enter account holder name: ");
        String accountHolderName = scanner.nextLine();
        System.out.print("Enter initial deposit: ");
        double initialDeposit = getDoubleInput();

        if (bank.createAccount(accountNumber, accountHolderName, initialDeposit)) {
            System.out.println("Account created successfully!");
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
        Account acc = getAccountFromUser();
        if (acc != null) {
            System.out.print("Enter deposit amount: ");
            double amount = getDoubleInput();
            acc.deposit(amount);
        }
    }

    private static void withdrawMoney() {
        Account acc = getAccountFromUser();
        if (acc != null) {
            System.out.print("Enter withdrawal amount: ");
            double amount = getDoubleInput();
            acc.withdraw(amount);
        }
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
