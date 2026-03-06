public class SavingsAccount extends BankAccount {

    private static final double MIN_BALANCE = 500;

    public SavingsAccount(String holderName, String accountType, double initialDeposit) {
        super(holderName, accountType, initialDeposit);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {

        if(getBalance() - amount < MIN_BALANCE) {
            throw new InsufficientBalanceException("Minimum balance of 500 must be maintained.");
        }

        super.withdraw(amount);
    }
}