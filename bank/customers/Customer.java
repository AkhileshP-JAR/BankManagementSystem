package bank.customers;

import bank.utils.BankAccount;
import bank.utils.InterestCalculator;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Customer extends JFrame {
    private BankAccount account;
    private String name;
    private String accountNumber;

    public Customer(BankAccount account) {
        this.account = account;
        setTitle("Customer Portal");
        setSize(300, 300);
        setLocation(450,190);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JButton depositButton = new JButton("Deposit Money");
        depositButton.setBounds(50, 50, 200, 30);
        add(depositButton);
        depositButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String amountStr = JOptionPane.showInputDialog("Enter amount to deposit:");
                double amount = Double.parseDouble(amountStr);
                account.deposit(amount);
                JOptionPane.showMessageDialog(null, "Deposited: " + amount);
            }
        });

        JButton withdrawButton = new JButton("Withdraw Money");
        withdrawButton.setBounds(50, 100, 200, 30);
        add(withdrawButton);
        withdrawButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String amountStr = JOptionPane.showInputDialog("Enter amount to withdraw:");
                double amount = Double.parseDouble(amountStr);
                if (account.withdraw(amount)) {
                    JOptionPane.showMessageDialog(null, "Withdrawn: " + amount);
                } else {
                    JOptionPane.showMessageDialog(null, "Insufficient balance.");
                }
            }
        });

        JButton interestButton = new JButton("Add Monthly Interest");
        interestButton.setBounds(50, 150, 200, 30);
        add(interestButton);
        interestButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double interest = InterestCalculator.calculateMonthlyInterest(account.getBalance());
                account.deposit(interest);
                JOptionPane.showMessageDialog(null, "Interest added: " + interest);
            }
        });

        // Add this button after the existing buttons
        JButton balanceButton = new JButton("Show Balance");
        balanceButton.setBounds(50, 200, 200, 30);
        add(balanceButton);
        balanceButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double currentBalance = account.getBalance();
                JOptionPane.showMessageDialog(null, "Current Balance: " + currentBalance);
            }
        });

    }

    public Customer(String name, String accountNumber) {
        this.name = name;
        this.accountNumber = accountNumber;
    }

    public String getName() {
        return name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void showCustomerPortal() {
        setVisible(true);
    }
}
