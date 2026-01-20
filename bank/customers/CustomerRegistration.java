package bank.customers;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import bank.utils.BankAccount;

public class CustomerRegistration extends JFrame {
    public CustomerRegistration() {
        setTitle("Customer Registration");
        setSize(300, 300);
        setLocation(450,190);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 80, 25);
        add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(100, 20, 165, 25);
        add(nameField);

        JLabel accountLabel = new JLabel("Account No:");
        accountLabel.setBounds(20, 60, 80, 25);
        add(accountLabel);

        JTextField accountField = new JTextField();
        accountField.setBounds(100, 60, 165, 25);
        add(accountField);

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(100, 100, 100, 30);
        add(registerButton);
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String accountNo = accountField.getText();
                BankAccount account = new BankAccount(name, accountNo);
                new Customer(account).showCustomerPortal();
            }
        });
    }

    public void showCustomerRegistration() {
        setVisible(true);
    }
}
