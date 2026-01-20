package bank.admin;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import bank.customers.Customer;
import bank.employees.Employee;

public class Admin extends JFrame {
    JTextArea displayArea;

    public Admin() {
        setTitle("Admin Portal");
        setSize(500, 400);
        setLocation(450,190);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JButton viewCustomersButton = new JButton("View Customers");
        viewCustomersButton.setBounds(50, 20, 150, 30);
        add(viewCustomersButton);
        viewCustomersButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // For demonstration, show dummy customer data
                ArrayList<Customer> customers = getCustomers();
                displayArea.setText("Customers:\n");
                for (Customer customer : customers) {
                    displayArea.append("Name: " + customer.getName() + ", Account No: " + customer.getAccountNumber() + "\n");
                }
            }
        });

        JButton viewEmployeesButton = new JButton("View Employees");
        viewEmployeesButton.setBounds(250, 20, 150, 30);
        add(viewEmployeesButton);
        viewEmployeesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // For demonstration, show dummy employee data
                ArrayList<Employee> employees = getEmployees();
                displayArea.setText("Employees:\n");
                for (Employee employee : employees) {
                    displayArea.append("ID: " + employee.getEmployeeId() + ", Name: " + employee.getName() + ", Position: " + employee.getPosition() + "\n");
                }
            }
        });

        displayArea = new JTextArea();
        displayArea.setBounds(50, 70, 400, 250);
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(50, 70, 400, 250);
        add(scrollPane);
    }

    private ArrayList<Customer> getCustomers() {
        // Dummy data for demonstration
        ArrayList<Customer> customers = new ArrayList<>();
        customers.add(new Customer("Avdhoot Gupte", "12345"));
        customers.add(new Customer("Swapnil Joshi", "67890"));
        customers.add(new Customer("Janardhan bhatt", "67340"));
        customers.add(new Customer("Bhau Kadam", "67820"));
        customers.add(new Customer("Akhshay Kumar", "67650"));

        return customers;
    }

    private ArrayList<Employee> getEmployees() {
        // Dummy data for demonstration
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("E001", "Ankush", "Manager"));
        employees.add(new Employee("E002", "Manasi", "Clerk"));
        employees.add(new Employee("E003", "Bhagyashree", "Accountant"));
        employees.add(new Employee("E005", "Suvrat", "Cashier"));
        employees.add(new Employee("E008", "Makarand", "Clerk"));

        return employees;
    }

    public void showAdminLogin() {
        setVisible(true);
    }
}
