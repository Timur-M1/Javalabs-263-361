
package com.example;

import com.example.domain.Employee;
import com.example.domain.Engineer;
import com.example.domain.Manager;
import com.example.domain.Admin;

public class EmployeeTest {

    public static void main(String[] args) {

        Engineer eng = new Engineer(101, "Timur Sultanov", 120_345.27);

        Manager mgr = new Manager(207, "Barbara Johnson",
                109_501.36, "Marketing");

        Admin adm = new Admin(304, "Bill Munroe", 75_002.34);

        printEmployee(eng);
        printEmployee(mgr);
        printEmployee(adm);

        System.out.println("Department: " + mgr.getDeptName());

        eng.raiseSalary(5000);

        System.out.println("\nSalary after increase: " + eng.getSalary());
    }

    private static void printEmployee(Employee emp) {
        System.out.println("\nEmployee ID: " + emp.getEmpId());
        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee Salary: " + emp.getSalary());
    }
}

