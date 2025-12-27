package com.saperp.modules.hr;

import com.saperp.core.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HRService {

    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null) {
            return employees; // Return empty list if no DB
        }

        String sql = "SELECT * FROM employees ORDER BY id";

        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Read hire_date as String and convert to Date using robust parsing
                String hireDateStr = rs.getString("hire_date");
                Date hireDate = parseDate(hireDateStr);

                Employee emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("department"),
                        rs.getString("position"),
                        rs.getDouble("salary"),
                        hireDate,
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("status"));
                employees.add(emp);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching employees: " + e.getMessage());
        }

        return employees;
    }

    public Employee getEmployeeById(int id) {
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return null;

        String sql = "SELECT * FROM employees WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String hireDateStr = rs.getString("hire_date");
                Date hireDate = parseDate(hireDateStr);

                return new Employee(
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("department"),
                        rs.getString("position"),
                        rs.getDouble("salary"),
                        hireDate,
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("status"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching employee: " + e.getMessage());
        }

        return null;
    }

    public boolean addEmployee(Employee emp) {
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return false;

        String sql = "INSERT INTO employees (first_name, last_name, department, position, " +
                "salary, hire_date, email, phone, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, emp.getFirstName());
            stmt.setString(2, emp.getLastName());
            stmt.setString(3, emp.getDepartment());
            stmt.setString(4, emp.getPosition());
            stmt.setDouble(5, emp.getSalary());
            stmt.setDate(6, emp.getHireDate());
            stmt.setString(7, emp.getEmail());
            stmt.setString(8, emp.getPhone());
            stmt.setString(9, emp.getStatus());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error adding employee: " + e.getMessage());
            return false;
        }
    }

    public boolean updateEmployee(Employee emp) {
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return false;

        String sql = "UPDATE employees SET first_name = ?, last_name = ?, department = ?, " +
                "position = ?, salary = ?, hire_date = ?, email = ?, phone = ?, status = ? " +
                "WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, emp.getFirstName());
            stmt.setString(2, emp.getLastName());
            stmt.setString(3, emp.getDepartment());
            stmt.setString(4, emp.getPosition());
            stmt.setDouble(5, emp.getSalary());
            stmt.setDate(6, emp.getHireDate());
            stmt.setString(7, emp.getEmail());
            stmt.setString(8, emp.getPhone());
            stmt.setString(9, emp.getStatus());
            stmt.setInt(10, emp.getId());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating employee: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteEmployee(int id) {
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return false;

        String sql = "DELETE FROM employees WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting employee: " + e.getMessage());
            return false;
        }
    }

    public List<Employee> searchEmployees(String keyword) {
        List<Employee> employees = new ArrayList<>();
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return employees;

        String sql = "SELECT * FROM employees WHERE first_name LIKE ? OR last_name LIKE ? " +
                "OR department LIKE ? OR position LIKE ? ORDER BY id";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            String pattern = "%" + keyword + "%";
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            stmt.setString(3, pattern);
            stmt.setString(4, pattern);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String hireDateStr = rs.getString("hire_date");
                Date hireDate = parseDate(hireDateStr);

                Employee emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("department"),
                        rs.getString("position"),
                        rs.getDouble("salary"),
                        hireDate,
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("status"));
                employees.add(emp);
            }
        } catch (SQLException e) {
            System.err.println("Error searching employees: " + e.getMessage());
        }

        return employees;
    }

    private Date parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            // Try standard SQL format: YYYY-MM-DD
            return Date.valueOf(dateStr);
        } catch (IllegalArgumentException e) {
            try {
                // Try parsing as millisecond timestamp (sometimes SQLite stores it this way)
                long timestamp = Long.parseLong(dateStr);
                return new Date(timestamp);
            } catch (NumberFormatException nfe) {
                System.err.println("Failed to parse date: " + dateStr);
                return null;
            }
        }
    }
}
