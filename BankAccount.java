public class BankAccount {

    private static int accountCounter = 1000;

    private int accountNumber;
    private String holderName;
    private String accountType;
    private double balance;

    // Constructor
    public BankAccount(String holderName, String accountType, double initialDeposit) {
        this.accountNumber = ++accountCounter;
        this.holderName = holderName;
        this.accountType = accountType;
        this.balance = initialDeposit;
    }

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit Method
    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) throws InsufficientBalanceException {
        if(amount > balance) {
            throw new InsufficientBalanceException("Not enough balance!");
        }
        balance -= amount;
        System.out.println("Withdrawal successful!");
    }

    // Display Account Details
    public void displayAccountDetails() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }
}