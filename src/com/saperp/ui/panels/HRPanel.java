package com.saperp.ui.panels;

import com.saperp.modules.hr.Employee;
import com.saperp.modules.hr.HRService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.text.SimpleDateFormat;

public class HRPanel extends JPanel {

    private HRService hrService;
    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private JTextField firstNameField, lastNameField, deptField, posField, salaryField, emailField, phoneField,
            searchField;
    private JFormattedTextField hireDateField;
    private JComboBox<String> statusCombo;
    private Employee selectedEmployee;

    public HRPanel() {
        hrService = new HRService();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Top Panel - Search
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search:"));
        searchField = new JTextField(20);
        searchPanel.add(searchField);
        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(e -> performSearch());
        searchPanel.add(searchBtn);
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadEmployees());
        searchPanel.add(refreshBtn);

        // Center Panel - Table
        String[] columns = { "ID", "First Name", "Last Name", "Department", "Position", "Salary", "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        employeeTable = new JTable(tableModel);
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        employeeTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedEmployee();
            }
        });
        JScrollPane scrollPane = new JScrollPane(employeeTable);

        // Right Panel - Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Employee Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        // First Name
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("First Name:"), gbc);
        gbc.gridx = 1;
        firstNameField = new JTextField(15);
        formPanel.add(firstNameField, gbc);
        row++;

        // Last Name
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Last Name:"), gbc);
        gbc.gridx = 1;
        lastNameField = new JTextField(15);
        formPanel.add(lastNameField, gbc);
        row++;

        // Department
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Department:"), gbc);
        gbc.gridx = 1;
        deptField = new JTextField(15);
        formPanel.add(deptField, gbc);
        row++;

        // Position
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Position:"), gbc);
        gbc.gridx = 1;
        posField = new JTextField(15);
        formPanel.add(posField, gbc);
        row++;

        // Salary
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Salary:"), gbc);
        gbc.gridx = 1;
        salaryField = new JTextField(15);
        formPanel.add(salaryField, gbc);
        row++;

        // Hire Date
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Hire Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        hireDateField = new JFormattedTextField(new SimpleDateFormat("yyyy-MM-dd"));
        hireDateField.setColumns(15);
        formPanel.add(hireDateField, gbc);
        row++;

        // Email
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(15);
        formPanel.add(emailField, gbc);
        row++;

        // Phone
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(15);
        formPanel.add(phoneField, gbc);
        row++;

        // Status
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        statusCombo = new JComboBox<>(new String[] { "ACTIVE", "INACTIVE", "TERMINATED" });
        formPanel.add(statusCombo, gbc);
        row++;

        // Buttons
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(e -> addEmployee());
        JButton updateBtn = new JButton("Update");
        updateBtn.addActionListener(e -> updateEmployee());
        JButton deleteBtn = new JButton("Delete");
        deleteBtn.addActionListener(e -> deleteEmployee());
        JButton clearBtn = new JButton("Clear");
        clearBtn.addActionListener(e -> clearForm());

        btnPanel.add(addBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(clearBtn);
        formPanel.add(btnPanel, gbc);

        // Layout
        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(formPanel, BorderLayout.EAST);

        // Load initial data
        loadEmployees();
    }

    private void loadEmployees() {
        tableModel.setRowCount(0);
        for (Employee emp : hrService.getAllEmployees()) {
            tableModel.addRow(new Object[] {
                    emp.getId(),
                    emp.getFirstName(),
                    emp.getLastName(),
                    emp.getDepartment(),
                    emp.getPosition(),
                    String.format("%.2f", emp.getSalary()),
                    emp.getStatus()
            });
        }
    }

    private void performSearch() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadEmployees();
            return;
        }

        tableModel.setRowCount(0);
        for (Employee emp : hrService.searchEmployees(keyword)) {
            tableModel.addRow(new Object[] {
                    emp.getId(),
                    emp.getFirstName(),
                    emp.getLastName(),
                    emp.getDepartment(),
                    emp.getPosition(),
                    String.format("%.2f", emp.getSalary()),
                    emp.getStatus()
            });
        }
    }

    private void loadSelectedEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow >= 0) {
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            selectedEmployee = hrService.getEmployeeById(id);

            if (selectedEmployee != null) {
                firstNameField.setText(selectedEmployee.getFirstName());
                lastNameField.setText(selectedEmployee.getLastName());
                deptField.setText(selectedEmployee.getDepartment());
                posField.setText(selectedEmployee.getPosition());
                salaryField.setText(String.valueOf(selectedEmployee.getSalary()));
                hireDateField.setText(selectedEmployee.getHireDate().toString());
                emailField.setText(selectedEmployee.getEmail());
                phoneField.setText(selectedEmployee.getPhone());
                statusCombo.setSelectedItem(selectedEmployee.getStatus());
            }
        }
    }

    private void addEmployee() {
        try {
            Employee emp = new Employee();
            emp.setFirstName(firstNameField.getText().trim());
            emp.setLastName(lastNameField.getText().trim());
            emp.setDepartment(deptField.getText().trim());
            emp.setPosition(posField.getText().trim());
            emp.setSalary(Double.parseDouble(salaryField.getText().trim()));
            emp.setHireDate(Date.valueOf(hireDateField.getText().trim()));
            emp.setEmail(emailField.getText().trim());
            emp.setPhone(phoneField.getText().trim());
            emp.setStatus((String) statusCombo.getSelectedItem());

            if (hrService.addEmployee(emp)) {
                JOptionPane.showMessageDialog(this, "Employee added successfully!");
                loadEmployees();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add employee", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateEmployee() {
        if (selectedEmployee == null) {
            JOptionPane.showMessageDialog(this, "Please select an employee first", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            selectedEmployee.setFirstName(firstNameField.getText().trim());
            selectedEmployee.setLastName(lastNameField.getText().trim());
            selectedEmployee.setDepartment(deptField.getText().trim());
            selectedEmployee.setPosition(posField.getText().trim());
            selectedEmployee.setSalary(Double.parseDouble(salaryField.getText().trim()));
            selectedEmployee.setHireDate(Date.valueOf(hireDateField.getText().trim()));
            selectedEmployee.setEmail(emailField.getText().trim());
            selectedEmployee.setPhone(phoneField.getText().trim());
            selectedEmployee.setStatus((String) statusCombo.getSelectedItem());

            if (hrService.updateEmployee(selectedEmployee)) {
                JOptionPane.showMessageDialog(this, "Employee updated successfully!");
                loadEmployees();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update employee", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteEmployee() {
        if (selectedEmployee == null) {
            JOptionPane.showMessageDialog(this, "Please select an employee first", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete " + selectedEmployee.getFullName() + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (hrService.deleteEmployee(selectedEmployee.getId())) {
                JOptionPane.showMessageDialog(this, "Employee deleted successfully!");
                loadEmployees();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete employee", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearForm() {
        firstNameField.setText("");
        lastNameField.setText("");
        deptField.setText("");
        posField.setText("");
        salaryField.setText("");
        hireDateField.setText("");
        emailField.setText("");
        phoneField.setText("");
        statusCombo.setSelectedIndex(0);
        selectedEmployee = null;
        employeeTable.clearSelection();
    }
}
