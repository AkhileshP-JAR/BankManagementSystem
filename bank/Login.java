package bank;

import bank.customers.CustomerRegistration;
import bank.employees.Employee;
import bank.admin.Admin;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame {
    private JButton customerLoginButton;
    private JButton employeeLoginButton;
    private JButton adminLoginButton;

    public Login() {
        setTitle("Bank Management System Login");
        setSize(300, 300);
        setLocation(450,190);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        customerLoginButton = new JButton("Customer Login");
        customerLoginButton.setBounds(50, 20, 200, 30);
        add(customerLoginButton);
        customerLoginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CustomerRegistration().showCustomerRegistration();
            }
        });

        employeeLoginButton = new JButton("Employee Login");
        employeeLoginButton.setBounds(50, 70, 200, 30);
        add(employeeLoginButton);
        employeeLoginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Employee().showEmployeeLogin();
            }
        });

        adminLoginButton = new JButton("Admin Login");
        adminLoginButton.setBounds(50, 120, 200, 30);
        add(adminLoginButton);
        adminLoginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Admin().showAdminLogin();
            }
        });
    }

    public void showLogin() {
        setVisible(true);
    }
}
