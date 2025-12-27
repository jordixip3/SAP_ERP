package com.saperp.debug;

import com.saperp.modules.hr.HRService;
import com.saperp.modules.hr.Employee;
import java.util.List;

public class DBCheck {
    public static void main(String[] args) {
        HRService hrService = new HRService();
        try {
            List<Employee> employees = hrService.getAllEmployees();
            System.out.println("Successfully fetched " + employees.size() + " employees.");
            for (Employee emp : employees) {
                System.out.println(
                        "ID: " + emp.getId() + ", Name: " + emp.getFullName() + ", Date: " + emp.getHireDate());
            }
        } catch (Exception e) {
            System.err.println("CRASH DETECTED:");
            e.printStackTrace();
        }
    }
}
