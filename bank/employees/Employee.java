package bank.employees;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Employee extends JFrame {
    private JTextField employeeIdField;
    private JTextField nameField;
    private JTextField positionField;
    private String employeeId;
    private String name;
    private String position;

    public Employee() {
        setTitle("Employee Portal");
        setSize(300, 300);
        setLocation(450,190);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel employeeIdLabel = new JLabel("Employee ID:");
        employeeIdLabel.setBounds(20, 20, 100, 25);
        add(employeeIdLabel);

        employeeIdField = new JTextField();
        employeeIdField.setBounds(120, 20, 150, 25);
        add(employeeIdField);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 60, 100, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(120, 60, 150, 25);
        add(nameField);

        JLabel positionLabel = new JLabel("Position:");
        positionLabel.setBounds(20, 100, 100, 25);
        add(positionLabel);

        positionField = new JTextField();
        positionField.setBounds(120, 100, 150, 25);
        add(positionField);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(100, 140, 100, 30);
        add(loginButton);
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Perform login validation here
                String employeeId = employeeIdField.getText();
                String name = nameField.getText();
                String position = positionField.getText();

                // For now, just display the entered information
                JOptionPane.showMessageDialog(null, "Employee ID: " + employeeId + "\nName: " + name + "\nPosition: " + position);
            }
        });
    }
    public Employee(String employeeId, String name, String position) {
        this.employeeId = employeeId;
        this.name = name;
        this.position = position;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public void showEmployeeLogin() {
        setVisible(true);
    }
}
