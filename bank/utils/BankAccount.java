package bank.utils;

public class BankAccount {
    private String accountHolderName;
    private String accountNumber;
    private double balance;
    private static final double MAX_DEPOSIT = 50000;

    public BankAccount(String accountHolderName, String accountNumber) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = 0;
    }

    public void deposit(double amount) {
        if (amount <= MAX_DEPOSIT) {
            balance += amount;
        } else {
            System.out.println("Deposit amount exceeds the maximum limit.");
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        } else {
            return false;
        }
    }

    public double getBalance() {
        return balance;
    }
}
